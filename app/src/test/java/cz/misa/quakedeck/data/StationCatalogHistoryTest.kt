package cz.misa.quakedeck.data

import java.time.Instant
import org.json.JSONArray
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class StationCatalogHistoryTest {
    private val catalog = StationCatalog.parseBundledCatalog(
        """
        {
          "version": 1,
          "source": "Japan Meteorological Agency (JMA)",
          "stations": [
            ["3520602", "防府市台道", "山口県", 34.04, 131.51, "地方公共団体", "552", "山口県中部", "3520600"],
            ["3520601", "防府市寿町", "山口県", 34.05, 131.56, "地方公共団体", "552", "山口県中部", "3520600"]
          ],
          "retiredStations": [
            ["3520600", "防府市台道", "山口県", 34.03, 131.49, "地方公共団体", "552", "山口県中部", "3520600"],
            ["3520603", "防府市旧観測点", "山口県", 34.02, 131.50, "地方公共団体", "552", "山口県中部", "3520600"]
          ],
          "retiredAt": "2026-11-19T03:00:00Z",
          "stationNameAliases": { "3520601": ["防府市寿"] }
        }
        """.trimIndent()
    )
    private val beforeCutover = Instant.parse("2026-11-19T02:59:59Z")
    private val cutover = Instant.parse("2026-11-19T03:00:00Z")

    @Test
    fun nameOnlyReportResolvesToSiteInUseAtEventTime() {
        val previous = catalog.resolve(null, "山口県", "防府市台道", beforeCutover)
        val current = catalog.resolve(null, "山口県", "防府市台道", cutover)

        assertEquals("3520600", previous?.code)
        assertEquals(131.49, previous!!.longitude, 0.0)
        assertEquals("3520602", current?.code)
        assertEquals(131.51, current!!.longitude, 0.0)
        assertEquals(current, catalog.resolve(null, "山口県", "防府市台道", null))
        assertEquals("3520600", catalog.resolve(null, "", "防府市台道", beforeCutover)?.code)
    }

    @Test
    fun exactCodeResolvesRetiredSiteWithoutAddingItToActiveCatalogue() {
        assertEquals(listOf("3520602", "3520601"), catalog.activeStations.map { it.code })
        assertEquals("3520600", catalog.byCode["3520600"]?.code)
        assertEquals("3520600", catalog.resolve("3520600", "山口県", "防府市台道", cutover)?.code)
        assertNull(catalog.resolve(null, "山口県", "防府市旧観測点", cutover))
        assertEquals("3520603", catalog.resolve(null, "山口県", "防府市旧観測点", beforeCutover)?.code)
    }

    @Test
    fun formerNameStillResolvesToUnchangedStationCode() {
        val current = catalog.resolve(null, "山口県", "防府市寿町", cutover)

        assertEquals("3520601", current?.code)
        assertEquals(current, catalog.resolve(null, "山口県", "防府市寿", beforeCutover))
        assertEquals(current, catalog.resolve(null, "山口県", "防府市寿", cutover))
    }

    @Test
    fun mergedReportsKeepRetiredIdentityWhenAnUpdateOmitsTheCode() {
        val previous = IntensityPoint("防府市台道", "2", latitude = 34.03, longitude = 131.49,
            stationCode = "3520600")
        val nameOnly = IntensityPoint("防府市台道", "3")

        assertEquals(listOf(previous.copy(intensity = "3")),
            mergeConfirmedIntensityPoints(listOf(previous), listOf(nameOnly)))
        val separateStation = nameOnly.copy(stationCode = "3520602")
        assertEquals(listOf(previous, separateStation),
            mergeConfirmedIntensityPoints(listOf(previous), listOf(separateStation)))
    }

    @Test
    fun originalBundleNeedsNoRetirementFields() {
        val original = StationCatalog.parseBundledCatalog(JSONObject()
            .put("version", 1)
            .put("source", "Japan Meteorological Agency (JMA)")
            .put("stations", JSONArray())
            .toString())

        assertEquals(emptyList<SeismicStation>(), original.retiredStations)
        assertNull(original.resolve(null, "山口県", "防府市台道", beforeCutover))
    }
}
