# Differentiate city reporting units

## Objective

Give English users distinct, useful station/locality names instead of repeated
municipality-only labels such as `Yatsushiro City`, while preserving the full
Japanese station names and keeping every English value attributable to a source.
The eventual naming rule must be shared by report rows and deep-zoom map labels.

## User decisions already made

- Japanese station names stay unchanged.
- Prefer a confidently matched official DAABR English locality name.
- If DAABR has no English name or the DAABR/GSI match remains unresolved, a
  manually verified Google Maps English locality label is an acceptable fallback.
- Mark Google-derived values with separate provenance such as
  `Google Maps matched`; never describe them as official DAABR names.
- If Google Maps is ambiguous or conflicts with stronger evidence, retain the
  app's current city-level English name rather than guessing.
- Record the Maps URL, check date, displayed Japanese and English locality, and
  a short verification note for each Maps fallback.
- The future station-details UI may disclose: `English locality name based on
  Google Maps.`
- Research/table preparation and app implementation are separate approval steps.
- A municipality-level English name is acceptable when the full current bundled
  station catalogue contains exactly one reporting station in that municipality.
  The check must include already approved/mapped stations, not only unresolved
  rows.
- The user approved municipality-level names for the 13 singleton cases listed
  below. Do not spend further time searching for neighbourhood names for them.
- Prefer a verified official facility identity over a street/locality label when
  it more clearly identifies the physical reporting station for non-Japanese
  users.
- Maintain detailed provenance for every bundled station so a future details UI
  can show an exact published address, facility name, provider-station identity,
  coordinates, and evidence links where known. A blank exact address means
  unknown; never manufacture one from the catalogue's rounded coordinates.

## Completed

- 2026-09-02 catalogue-source migration: all 4,360 station rows and all nine
  fields exactly match a new derivation from the official JMA map plus XML
  code-table worksheet 24. Only top-level `catalog` provenance changed in the
  research JSON; station research, approved English names and the workbook were
  preserved. The repeatable builder now retains the full official provenance.
  See [audit and migration record](../outputs/jma-station-migration-audit/2026-09-02/README.md).

- Confirmed the original issue: the source preserves full Japanese identities,
  but the English/Czech place-name path reduces station labels to the translated
  municipality prefix.
- Audited 563 ambiguous stations from
  `app/src/main/res/raw/jma_intensity_stations.json` against the user-supplied
  DAABR town/aza master at `tools/source/mt_town_all.csv`.
- Used official JMA/NIED metadata where available and GSI reverse geocoding for
  coordinate-based candidate matching.
- Generated `outputs/station-name-audit/ambiguous_station_name_audit.xlsx` with
  `Summary`, `Proposed Mapping`, `DAABR Candidates`, `Needs Research`, and
  `Station Sources` sheets. The final sheet contains one provenance row for
  every bundled station. Recorded workbook SHA-256:
  `55054D49123B3DF117C498759EC1FD01BAB3AC0DAA5707C5B7AC2BF5C6F64B09`.
- Generated machine-readable
  `outputs/station-name-audit/station_metadata_sources.json` from the same
  repeatable builder. It contains 4,360 unique station codes, 673 sourced
  addresses, 790 precise NIED provider-coordinate matches out of 800 NIED
  catalogue stations, and 2,898 catalogue-only records. The ten unmatched NIED
  records are explicitly counted; catalogue-only coordinates are not treated
  as exact addresses. Recorded JSON SHA-256:
  `1ADEF220938B106479CC1B0AED78C3883DC9CEC37100A10F571458E9B0E1DFF9`.
- Added repeatable audit tooling and caches under `tools/station_names/`.
- Confirmed station `4320231` (`八代市鏡町`) from its official installation
  address as `鏡町内田` / `Kagamimachi Uchida`, not `Kagamimachi Kagami`.
- Audit result: 469 proposed DAABR English assignments, comprising 38 address
  confirmed, 56 provider-coordinate matched, 365 coordinate matched, and 10
  coordinate-envelope matched. A further 50 have a known locality but no DAABR
  English romanization; 44 remain unresolved. No duplicate station codes exist.
- Cross-checked all 94 research rows against all 4,360 stations in the current
  bundled catalogue, including already approved mappings. Thirteen rows are the
  sole reporting station in their municipality; the other 81 rows belong to 55
  municipalities containing multiple reporting stations.
- The user approved these 13 municipality-level English mappings:
  - `0130431` `新篠津村第４７線` -> `Shinshinotsu`
  - `0110740` `札幌西区琴似` -> `Sapporo Nishi Ward`
  - `0111040` `札幌清田区平岡` -> `Sapporo Kiyota Ward`
  - `0122632` `砂川市西７条` -> `Sunagawa`
  - `0142831` `長沼町中央` -> `Naganuma`
  - `0145332` `東神楽町南１条` -> `Higashikagura`
  - `0145431` `当麻町３条` -> `Toma`
  - `0154301` `美幌町東３条` -> `Bihoro`
  - `0163820` `中札内村東２条` -> `Nakasatsunai`
  - `2821633` `高砂市荒井町` -> `Takasago`
  - `4038231` `水巻町頃末` -> `Mizumaki`
  - `4120431` `多久市北多久町` -> `Taku`
  - `4351331` `球磨村渡` -> `Kuma`
- Updated `ambiguous_station_name_audit.xlsx`: those 13 Proposed Mapping rows
  now carry the approved municipality English names and are marked ready; the
  same 13 rows were removed from `Needs Research`.
- The user approved two verified Sapporo facility identities:
  - `0110100` `札幌中央区北２条` -> `JMA Sapporo Regional Headquarters`.
    JMA publishes `札幌市中央区北2条西18-2（札幌管区気象台）` and officially
    uses the English facility name `Sapporo Regional Headquarters`.
  - `0110140` `札幌中央区南４条` -> `Sapporo Chuo Fire Station`. Sapporo
    identifies ward intensity as measured at the ward fire station, locates the
    Chuo Fire Station at `札幌市中央区南4条西10丁目`, and publishes that English
    name.
- Encoded all 13 municipality approvals, both Sapporo facility approvals, and
  the existing `4320231` Yatsushiro confirmation in the repeatable builder so a
  workbook regeneration preserves the decisions. `0110140` was removed from
  `Needs Research`, leaving 80 rows.
- The user approved both Kutchan identities:
  - `0140000` `倶知安町南１条` ->
    `JMA Kutchan Special Automated Weather Station`. JMA publishes the address
    `虻田郡倶知安町南1条東3-1（倶知安特別地域気象観測所）`.
  - `0140020` `倶知安町北４条` -> `K-NET Kutchan`. NIED identifies the
    precise provider station as K-NET `HKD144` `KUCCHAN`; the user-supplied
    Google Street View link visibly places its enclosure at
    `北海道虻田郡倶知安町北6条東7丁目` / `7 Chome Kita 6 Johigashi, Kutchan,
    Abuta District, Hokkaido 044-0006`.
- Recorded the future station-card location note for `0140020`: `Located in the
  southwestern corner of the grounds of the Shu Ogawara Museum of Art.`
- Encoded both Kutchan approvals and their provenance in the repeatable builder,
  workbook, and JSON source export. `0140020` was removed from `Needs Research`,
  leaving 79 rows; `0140000` was already research-ready from its official JMA
  address, so its approval changes the selected English identity without
  reducing the research count a second time.
- The station-information card now consumes a compact runtime projection of
  `station_metadata_sources.json`. The APK pre-build regenerates that projection
  every time, validates the source schema, requires exactly 4,360 unique
  seven-digit station codes, and carries published address, facility, provider
  identity, coordinates, note, and municipality English-name fields. The audit
  JSON itself remains authoritative and is not moved or rewritten.
- The same generated projection now derives the complete stable administrative
  relationships already present in the audit source: 188 code-keyed JMA
  reporting areas and 1,894 code-keyed municipality parents. The build combines
  those records with the bundled JMA English dictionary and validates that every
  station-backed reporting area has a non-Japanese English label. No audit-source
  row or workbook field was edited for this extension.
- The card explicitly reports an unavailable address when the published-address
  field is blank; it does not promote catalogue or provider coordinates into an
  inferred street address.

## Why this approach was used

The published Japanese station label can be a shortened locality prefix, so
name-only matching can select the wrong neighbourhood. Stable station codes,
official installation addresses, provider coordinates, DAABR vocabulary, and
recorded confidence make the result reproducible and auditable. The workbook
keeps research separate from runtime behavior, while one future shared resolver
will keep list and map labels consistent.

## Current unfinished point

The active application catalogue contains 4,361 stations with English labels.
The station-information card reads the saved placement records from
[`station_metadata_sources.json`](../outputs/station-name-audit/station_metadata_sources.json)
through the generated station details. Placement research is paused.

| Active placement status | Stations |
| --- | ---: |
| Exact published Japanese address | 4,262 |
| Documented facility, exact address still open | 14 |
| Locality only, facility or exact address still open | 85 |
| **Total** | **4,361** |

Of the 85 locality-only stations, 72 were already in the placement research
queue and 13 entered it with the November catalogue update. The 13 retired
records sit outside these totals. The Yamanashi source-recovery qualification
below still requires follow-up.

### November 18–19 catalogue update and 2 December placement checkpoint

QuakeDeck `0.10.4-dev.7` (versionCode `256`) uses the 18 November 2026 JMA
XML code tables and the changes effective 19 November at 12:00 JST. Tsuruga
Chuo `1820220` is the one additional active station. Thirteen relocated
stations received successor codes, with the old codes and their placement
records retained for earlier reports. Hofu `3520601` was renamed to Hofu
Kotobukicho under the same code and with the same City Hall address. Historical
lookup accepts the former Japanese label. JMA's code-table entry `1336172`
has no matching station on its published map and remains outside the active
catalogue.
[JMA code archive](https://xml.kishou.go.jp/jmaxml_20261118_Code.zip) · [JMA activation notice](https://xml.kishou.go.jp/20261019_jmaxml_info.pdf#page=3) · [JMA station map](https://www.jma.go.jp/jma/kishou/know/jishin/intens-st/index.html)

| Retired code | Active code | Current placement status |
| --- | --- | --- |
| `0242530` | `0242531` | **Exact.** Kazamaura Village Hall, 青森県下北郡風間浦村大字易国間字古野44番地7. The village drawing marks the seismometer on the hall grounds. [Drawing](https://www.kazamaura.jp/cms/wp-content/uploads/2024/08/19b95989b651a9b7fb2ab28839084343.pdf#page=12) · [Published address](https://www.kazamaura.jp/?p=61554) |
| `1320631` | `1320632` | Fuchu Miyanishicho. The installation contract lists the City Hall Hanare and three other work sites. The meter's site is unverified. |
| `1621034` | `1621038` | Nanto Kitagawa. The transfer of civic functions to Kitagawa gives a lead. The meter's receiving site is unverified. |
| `1920820` | `1920821` | Minami-Alps Ashiyasu Ashikura. NIED identifies the instrument as `YMN011`. The current site's numbered address is open. |
| `1934630` | `1934633` | Ichikawamisato Ueno. The former Mitama branch property was offered for sale with subdivision planned. A town road separates the building and car park. The current meter site is open. [Assembly bulletin](https://www.town.ichikawamisato.yamanashi.jp/40administration/01assembly/files/R8_8_85.pdf#page=8) · [Committee minutes](https://www.town.ichikawamisato.yamanashi.jp/catetemp1/files/20260324_kaigiroku.pdf#page=5) |
| `2323334` | `2323339` | Kiyosu Sukaguchi. The new West Building and the predecessor's South Building are separate. The receiving premises are open. |
| `4120243` | `4120244` | Karatsu Ochi. Civic operations moved to the annex. The new meter's property is unverified. |
| `4120933` | `4120934` | Ureshino Shimojuku Otsu. The replacement City Hall uses the previous civic address. The new meter site within or outside those grounds is unverified. |
| `4132732` | `4132734` | Yoshinogari Mitagawa. The new consolidated town hall is a candidate. The fiscal 2026 budget funds relocation work without specifying this instrument's destination. [Budget](https://www.town.yoshinogari.lg.jp/material/files/group/6/R080100.pdf#page=145) |
| `4132733` | `4132735` | Yoshinogari Higashisefuri. The former office and community center grounds are documented for the retired station. The successor's premises are open. |
| `4520631` | `4520632` | Hyuga Togocho Yamage. Togo office services moved to Yamage Kanoto 273-1 before the JMA cutover. The meter's destination is open. |
| `4520120` | `4520122` | Miyazaki Yoshimuracho. NIED records `MYZ013` moving on 6 August. The installation address following that move is open. |
| `4622332` | `4622333` | Minamikyushu Chirancho Kori. The relocation award names only the city. The city hall and fire station are separate candidate properties. [Award](https://www.city.minamikyushu.lg.jp/material/files/group/4/keiyakukohyo_0807.pdf#page=25) |

Tsuruga Chuo `1820220` is locality-only. The official network inventory
identifies the instrument as `FKI007`. Its numbered site address is open.
[Network inventory](https://www.jishin.go.jp/main/kansoku/kansoku26/strong_og_2026.html)

The latest searches produced no additional verified placements. When research
resumes, seek installation, commissioning, or inspection records that identify
the physical destination. The 19 November 02:22 JST observations predate the
cutover and refer to the outgoing codes. Their locations remain documented
with the retired records.

### Previous placement research checkpoint — 30 November 2026

Mugegawa moved from locality-only to documented facility. Of 4,360 stations,
4,286 now have a published facility address or a documented facility. Exact
address coverage remains at 4,273. There are 13 documented facilities awaiting
address verification and 74 locality-only records.

- **Mugegawa (`2120533`).** Three observation maps place the station at the
  southern approach to Mugegawa Branch Office. The city's hazard map
  distinguishes the driveway and branch parking from the school grounds
  across the road. The city publishes Hachiman 1446-1 for the office building.
  The station's numbered installation property remains unverified.
  [Mino observation map](https://www.j-risq.bosai.go.jp/report/mun/21207/R/20261108010451/0089/00001/R-20261108010451-0089-00001-GSI_OBS.png) · [Seki hazard map](https://www.city.seki.lg.jp/bousai/cmsfiles/contents/0000006/6497/hatiman2-2%28R4.2%29.pdf) · [Branch office address](https://www.city.seki.lg.jp/0000001051.html)
- **Takane (`2120342`).** Takayama's 2025 intensity-network relocation contract
  identifies Kamigahora as the work area. The January 2024 and November 2026
  maps place the reporting marker near the former branch site at 428. The
  contract summary leaves the equipment moved and its receiving site open.
  [Public procurement search, case 598000002024412000002332](https://www.i-ppi.jp/IPPI/SearchServices/Web/Search/Search.aspx?tab=4) · [January 2024 map](https://www.j-risq.bosai.go.jp/report/mun/20432/R/20240101161631/0130/00001/R-20240101161631-0130-00001-GSI_OBS.png) · [November 2026 map](https://www.j-risq.bosai.go.jp/report/mun/20432/R/20261108010451/0089/00001/R-20261108010451-0089-00001-GSI_OBS.png)
- **Hirukawa (`2120639`) and Yamaguchi (`2120640`).** JMA documents both 2011
  relocations. The observation maps preserve each station's later position at
  the published scale. The Hirukawa maps span the office fire and closure.
  The Yamaguchi meter move predates the 2014 consolidation of the office and
  community center. The precise host properties remain open.
  [JMA relocation notice](https://web.archive.org/web/20240705012918id_/https://xml.kishou.go.jp/20110412_jmaxml_info_2.pdf#page=9) · [Hirukawa city notice](https://www.city.nakatsugawa.lg.jp/material/files/group/6/20230516PR_hirukawasougoujimusyokasaitaiou.pdf) · [Yamaguchi office history](https://www.city.nakatsugawa.lg.jp/soshikikarasagasu/yamaguchi/local/1152.html)

Next, seek the installation plan or meter inventory for the Mugegawa approach
and the Takane contract's receiving site. For Hirukawa and Yamaguchi, seek the
2011 relocation site schedules to identify the individual properties.

The station JSON is an uncommitted local change on `main` at `3ce1169`.
Checkpoint SHA-256
`4B0EB28C3EBFAA7A5810FD57FD77E06677D44170DFEE12AA09637242D07F3E59`.

### Previous placement research checkpoint — 30 November 2026

Hanawa moved from locality-only to documented facility. Coverage is now
4,273 published addresses, 12 documented facilities awaiting an exact address,
and 75 locality-only records. A total of 4,285 of 4,360 stations have either a
published address or a documented facility.

- **Hanawa (`1021230`).** The observation maps place the meter near the boundary
  between the museum grounds and the nursery. The nursery architect confirms the
  nursery occupies the former schoolyard, supporting **Former Hanawa Elementary
  School Grounds** across the mapped area. The museum uses Hanawa 191 and the
  nursery uses Hanawa 215. The site drawings do not identify the meter, so its
  numbered address is still open.
  [Nursery architect](https://www.maa.jp/%E3%81%A1%E3%81%88%E3%81%AE%E3%81%BF%E4%BF%9D%E8%82%B2%E5%9C%92) · [Museum grounds tender drawings](https://portal.g-cals.e-gunma.lg.jp/ebia/servlet/f?file_no=00000000000001083995#page=1)
- **Fujikoto (`0534631`).** The predecessor and current reporting markers align
  at the published map scale across the code change. The installation property
  is still open.
  [September 2017 map](https://www.j-risq.bosai.go.jp/report/mun/05202/R/20170927052241/0110/00001/R-20170927052241-0110-00001-GSI_OBS.png) · [January 2018 map](https://www.j-risq.bosai.go.jp/report/mun/05202/R/20180124195151/0098/00001/R-20180124195151-0098-00001-GSI_OBS.png)
- **Wada (`1223439`) and Benjo (`4061033`).** The Wada comparison favors the
  civic center parking near the railway boundary. JMA confirms that Benjo moved
  in 2011, but the maps cannot distinguish the old and new lots.
  [Wada site plan](https://www.ktr.mlit.go.jp/chiba/pdf/12101001.pdf#page=2) · [Benjo relocation notice](https://web.archive.org/web/20240705070955id_/https://xml.kishou.go.jp/20110420_jmaxml_info_1.pdf#page=8)
- **Other saved source notes.** `0821540`, `1021232`, `1036631`, `1038330`,
  `1042431`, `2120234`, `2120340`, `2620231`, `2820935`, `2820937`, `2822231`,
  `2850130`, `4022737`, `4120237`, `4138731`, `4420932`, `4421336`, `4543130`,
  `4720731`, `4735433`, and `4735630`. These notes refine the evidence without
  changing those stations' placement categories.

Next, seek Hanawa's installation or maintenance record to distinguish 191 from
215. For Wada and Benjo, seek the installation layout or receiving-site record.

The station JSON is an uncommitted local change on `main` at `3ce1169`.
Checkpoint SHA-256
`AB49E7CB679C6B36C225DEEC0CF2A069C5C22DA5D2F56ED96465BC2FB0DB909F`.

### Previous placement research checkpoint — 29 November 2026

Since the previous workstream update, new source notes were saved for 15
stations. Coverage stands at 4,273 with a published facility address, 11 with a
documented facility awaiting address verification, and 76 with locality only.
In total, 4,284 of 4,360 have a published address or a documented facility.

- **Happo (`0534932`).** The current series started six days after the new town
  hall opened. The observation maps span both sides of the adjacent stream,
  leaving the host property open.
  [Town opening bulletin](https://www.town.happo.lg.jp/uploads/public/archive_0000000636_00/004_2009_10_2_3.pdf) · [Public parcel dataset](https://www.geospatial.jp/ckan/dataset/aigid-moj-05349)
- **Hagiwara (`2122034`).** The June 2017 map still shows the earlier position
  after the reporting code changed. The December map places the newer marker
  southwest of Seiun Hall. Seek the receiving site's installation record.
  [June observation](https://www.j-risq.bosai.go.jp/report/mun/21220/R/20170625070229/0077/00001/R-20170625070229-0077-00001-GSI_OBS.png) · [December observation](https://www.j-risq.bosai.go.jp/report/mun/21220/R/20171206001402/0058/00001/R-20171206001402-0058-00001-GSI_OBS.png)
- **Higashitsukumi (`2140136`).** JMA records a physical relocation. The current
  series began on the opening date of the replacement Kuze office. The mapped
  position still spans candidate properties on both sides of Route 303. Seek
  the installation schedule or a plan showing the instrument.
  [JMA relocation notice](https://xml.kishou.go.jp/20180613_jmaxml_info.pdf#page=3) · [Office opening bulletin](https://www.jaibigawa.or.jp/lsc/upfile/magazine/00/20/20_1_file.pdf)
- **Iwayamachi (`0521039`).** Three observation maps place the marker around the
  strip between the road and railway northwest of Ouchi General Branch. The
  visible parcel dataset leaves that strip without a numbered polygon. Seek
  the 2016 municipal installation or property-use record.
  [Observation map](https://www.j-risq.bosai.go.jp/report/mun/05210/R/20260701210851/0103/00001/R-20260701210851-0103-00001-GSI_OBS.png) · [Branch office listing](https://www.city.yurihonjo.lg.jp/shisetsu/1002005/1005602/1006191.html)
- **Other saved source notes.** `0521035`, `0521240`, `0854631`, `2121833`,
  `2122031`, `2850130`, `4120241`, `4120243`, `4735332`, `4735433`,
  and `4736130`.

**Follow-up leads.** At Nakago (`0821540`), the city calls the Genki Station
entrance-side parking part of the multipurpose hall grounds. Several observation
maps favor that area. Seek the meter installation drawing to confirm the numbered
lot. At Maizuru (`2620231`), JMA records a physical move on 12 May 2011. The
Building Research Institute documents its own instrument at City Hall. Seek the
Kyoto Prefecture move record for the reporting station's specific premises.
[City parking designation](https://www.city.kitaibaraki.lg.jp/docs/2023010500016/) · [JMA move notice](https://web.archive.org/web/20240705012918id_/https://xml.kishou.go.jp/20110412_jmaxml_info_2.pdf#page=9) · [Building Research Institute station table](https://www.kenken.go.jp/japanese/contents/publications/data/135/135_06.pdf)

The station JSON is an uncommitted local change on `main` at `3ce1169`.
Checkpoint SHA-256
`6F1E167E70AD21727D9F254E2F779DD4B6B3F7CB4B115DA09FF52D5C22D36FD4`.

### Previous placement research checkpoint — 29 November 2026

Two stations gained published facility addresses. Shimojishima Airport moved
from facility-only to published-address coverage, and Miyagawa moved from
locality-only to published-address coverage. The saved totals moved from
4,271 / 12 / 77 to 4,273 / 11 / 76. Together, 4,284 of 4,360 stations have a
published address or a documented facility.

- **Shimojishima Airport (4721439).** The station is on the Airport Management
  Office grounds, 沖縄県宮古島市伊良部字佐和田1739-4. City relocation records and
  subsequent observation maps support the operations compound. The Civil
  Aviation Bureau publishes this address for both management buildings there.
  [Council minutes](https://www.city.miyakojima.lg.jp/gyosei/gikai/files/syuuseui.pdf#page=24) · [Civil Aviation Bureau notice](https://www.cab.mlit.go.jp/wcab/file/pdf/b83940591e25f18a4e82e4b2939d4e34ead96f99.pdf#page=4)
- **Miyagawa (2121735).** The station is on the Miyagawa Development Office
  and Community Center grounds, 岐阜県飛騨市宮川町林50番地1. Reporting series
  changed on the same days as the office's temporary move in 2014 and its
  reopening in 2016. The city publishes the current grounds address.
  [Hida facility listing](https://www.city.hida.gifu.jp/map/s008.html) · [Reporting catalogue](https://www.data.jma.go.jp/eqev/data/bulletin/data/shindo/code_p.zip)

The exact meter locations within both facilities remain open. Source notes
for Tarama (4737530), Yobuko (4120241), and Ishigaki Maezato (4720731) were
updated. Their host facilities still need verification.

### Previous placement research checkpoint — 29 November 2026

Since the previous workstream update, the saved totals went from 4,260
published addresses, 11 facility-only records, and 89 locality-only records
to 4,271, 12, and 77 respectively. The latest batch added the Kakihara
address and documented the Aogaki host grounds. Together, 4,283 of 4,360
stations now have a published address or a documented facility.

- **Yufu Shonai Kakihara (4421335).** The saved host is Yufu City Hall
  Grounds. A study lists the reporting site at the same address the city
  publishes for the campus, 大分県由布市庄内町柿原302番地. The current observation
  maps and city site plan support the campus placement. The meter's precise
  position and individual lot remain open.
  [Seismic study](https://jishin.go.jp/main/chousakenkyuu/beppu_haneyama/h28/26_28Report_Chap3_3.pdf#page=84) · [City Hall guide](https://www.city.yufu.oita.jp/siseijouhou/sisetu/sisetu_cate1/tyousya_annai) · [Campus site plan](https://www.city.yufu.oita.jp/wp-content/uploads/2014/12/tyousyazoukaisyu.pdf#page=5)
- **Aogaki (2822332).** Archived and current observations support the
  Aogaki Community Center Grounds near its rear parking area. Some marker
  estimates reach the public riverside path, so the meter's exact address
  remains open.
  [2000 observation](https://www.j-risq.bosai.go.jp/report/mun/28223/R/20001006133006/0001/00001/R-20001006133006-0001-00001-GSI_OBS.png) · [2022 observation](https://www.j-risq.bosai.go.jp/report/mun/28223/R/20220311175941/0033/00001/R-20220311175941-0033-00001-GSI_OBS.png) · [Tamba parking notice](https://www.city.tamba.lg.jp/kurashi/gomi/7335.html)
- **Earlier leads resolved since the previous update.** Sumiyoshi (2810130)
  has a saved address at the elementary school grounds, 兵庫県神戸市東灘区住吉東町四丁目1番31号.
  Kitaibaraki (0821540) has a saved host at Nakago Multipurpose Hall Grounds.
  The city's directory and ordinance give conflicting lot numbers for the
  hall, so that address remains open.
- **Next checks.** Seek the original installation or maintenance site
  schedule for Tonaki (4735630) and Tarama (4737530). Their saved map
  estimates still span neighboring lots. For Kitaibaraki, seek the meter
  installation drawing or a site inventory that can settle the hall's lot
  number. For Aogaki, look for a site drawing or meter maintenance record
  that distinguishes the appointed meter site from the adjoining path.

### Previous placement research checkpoint — 29 November 2026

Three stations with documented facilities gained published addresses. The
saved totals moved from 4,257 / 14 / 89 to 4,260 / 11 / 89. The 89
locality-only stations still need a facility or address.

- **Makabe `0823134`.** The saved locality is Makabecho Ta (Nabeya).
  The shrine parcel and nearby school approach remain possible, so
  the facility and address fields are open.
- **Ochi `4120243`.** The saved facility is Ochi Civic Center Grounds.
  The reporting-code change in July 2024 preceded the office transfer from
  2055-1 to 2055-5 in 2025. The meter lot remains open.
- **Leads pending at this checkpoint.** Review Kitaibaraki's September 2017 council minutes,
  which name the Nakago Multipurpose Hall grounds for the meter
  (`0821540`). Recheck the lot numbers before assigning an address.
  In Kobe, compare Sumiyoshi `2810130` with the city survey of the
  elementary-school boundary and adjacent former school lot. These
  findings are pending in the station JSON and excluded from the saved totals.
  [Kitaibaraki council minutes](https://ssp.kaigiroku.net/tenant/kitaibaraki/MinuteView.html?council_id=22&schedule_id=2&minute_id=319&tab=plain) · [Kobe site survey](https://www.city.kobe.lg.jp/documents/86403/20260902132301.pdf)

### Previous placement research checkpoint — 29 November 2026

One station gained a published facility address, moving the saved totals
from 4,256 / 14 / 90 to 4,257 / 14 / 89.

- **Yumesaki `2820131`.** Observation maps place the marker around the
  south car park and entrance of Yumesaki Office. Himeji publishes the shared
  civic grounds address as 兵庫県姫路市夢前町前之庄2160番地. The instrument parcel
  remains unverified.
  [Yumesaki observation map](https://www.j-risq.bosai.go.jp/report/mun/28201/R/20260502182901/0091/00001/R-20260502182901-0091-00001-GSI_OBS.png) · [Himeji facility directory](https://www.city.himeji.lg.jp/shisei/0000007116.html) · [Himeji car park description](https://www.city.himeji.lg.jp/anzen/0000003997.html)
- **Hirukawa `2120639`.** November observation maps place the marker near the
  Hirukawa General Office west car park. The estimates span the lot and its
  road approach, so the record retains locality precision.
  [Hirukawa observation map](https://www.j-risq.bosai.go.jp/report/mun/21206/R/20261108010451/0089/00001/R-20261108010451-0089-00001-GSI_OBS.png) · [Nakatsugawa car park record](https://www.city.nakatsugawa.lg.jp/soshikikarasagasu/hirukawa/local/1247.html)
- **Still open.** Kitanagano `0521233` was narrowed to Chabatake. Historical
  and current maps agree at their published scale for Jinguji `0521240` and
  Ogita `0520431`. Current observations for Ieshima Maura `2820137` point to
  the southwestern headland near the marine center. These four records still
  need a host facility or published address.
  [Daisen civic area plan](https://www.city.daisen.lg.jp/archive/p20241001125445) · [Jinguji 2017 observation map](https://www.j-risq.bosai.go.jp/report/mun/05212/R/20170908222331/0059/00001/R-20170908222331-0059-00001-GSI_OBS.png) · [Ogita 2017 observation map](https://www.j-risq.bosai.go.jp/report/mun/05204/R/20170908222331/0059/00001/R-20170908222331-0059-00001-GSI_OBS.png) · [Ieshima observation map](https://www.j-risq.bosai.go.jp/report/mun/28201/R/20260106101901/0117/00001/R-20260106101901-0117-00001-GSI_OBS.png)

### Earlier placement research checkpoint — 29 November 2026

Since the preceding checkpoint, four stations gained a published facility
address and four gained a documented facility. Makabe returned to locality
precision after the school grounds assignment was rechecked. The saved totals
moved from 4,252 / 12 / 96 to 4,256 / 14 / 90.

| Station | Documented facility | Published Japanese address |
| --- | --- | --- |
| `0920635` | Ashio Administrative Center Grounds | 栃木県日光市足尾町通洞8番2号 |
| `4622332` | Former Minamikyushu City Hall Chiran Office Grounds | 鹿児島県南九州市知覧町郡6204番地 |
| `4120933` | Former Ureshino City Hall Grounds | 佐賀県嬉野市嬉野町大字下宿乙1185番地 |
| `4132732` | Former Yoshinogari Town Mitagawa Office Grounds | 佐賀県神埼郡吉野ヶ里町吉田321番地2 |

- The Ashio handover and observation map place the meter in the administrative
  center forecourt. The Chiran, Ureshino and Mitagawa addresses apply to
  historical reporting codes. Their successors `4622333`, `4120934` and
  `4132734` still need site verification.
  [Nikko facility directory](https://www.city.nikko.lg.jp/city_nikko/shisetsu/1/5928.html) · [Chiran property record](https://www.city.minamikyushu.lg.jp/material/files/group/5/jissiyouryouatoti.pdf) · [Ureshino ordinance](https://www1.g-reiki.net/city.ureshino/reiki_honbun/r277RG00000002.html) · [Mitagawa site plan](https://www.town.yoshinogari.lg.jp/material/files/group/48/bessatsu_keikaku.pdf) · [JMA reporting-code changes](https://xml.kishou.go.jp/20261019_jmaxml_info.pdf#page=3)
- The newly documented facilities awaiting an exact address are Maizuru City
  Hall and City Commemoration Hall `2620231`, Nanayama Civic Center `4120237`,
  former Higashisefuri Office and Community Center `4132733`, and Genkai
  Town Hall `4138731`.
  [Maizuru site plan](https://www.city.maizuru.kyoto.jp/cmsfiles/contents/0000008/8823/sankou_11_denki.pdf#page=8) · [Nanayama observation map](https://www.j-risq.bosai.go.jp/report/mun/40230/R/20260817063731/0006/00001/R-20260817063731-0006-00001-GSI_OBS.png) · [Higashisefuri observation map](https://www.j-risq.bosai.go.jp/report/mun/41327/R/20261119022231/0071/00001/R-20261119022231-0071-00001-GSI_OBS.png) · [Genkai project plan](https://www.town.genkai.lg.jp/uploaded/attachment/7773.pdf#page=8)
- **Makabe `0823134`.** Six recalibrated views place marker centers on Tamura
  Shrine's parcel in Makabecho Ta. The uncertainty reaches the road, so the
  station record retains the locality and leaves the premises open.
  [Sakuragawa observation map](https://www.j-risq.bosai.go.jp/report/mun/08231/R/20260401100641/0066/00001/R-20260401100641-0066-00001-GSI_OBS.png)
- **Open sites.** The Sumiyoshi `2810130` evidence favors the elementary
  school grounds, but the observation uncertainty overlaps the adjoining
  cleared parcel. In Gifu, the 2010 inspection documents car parks at Motosu
  Neo `2121833` and Ibigawa Nishiyokoyama `2140133`. Recent maps do not
  establish the current host property for either meter. Ochi `4120243` retains
  the former civic-center grounds, with the individual lot open. Karatsu
  documents separate old and new access and parking during demolition.
  [Sumiyoshi parcel survey](https://www.city.kobe.lg.jp/documents/86403/20260902132301.pdf) · [Gifu inspection](https://www.jma.go.jp/jma/press/1003/30b/sindokei_hyouka_20100330.pdf#page=7) · [Ochi demolition notice](https://www.city.karatsu.lg.jp/page/50447.html)

### Previous placement research checkpoint — 29 November 2026

Since the previous checkpoint, three locality-only records gained published
facility addresses and two gained documented facilities. The remaining
locality-only count fell from 101 to 96.

| Station | Documented facility | Published Japanese address |
| --- | --- | --- |
| `2920734` | Gojo City Hall Grounds | 奈良県五條市岡口1丁目3番1号 |
| `2520340` | Nagahama City Hall Grounds | 滋賀県長浜市八幡東町632番地 |
| `2150130` | Sakahogi Elementary School Grounds | 岐阜県加茂郡坂祝町取組35番地2 |

- The meteorological observatory confirms that Gojo's meter moved with City
  Hall. Three observation maps place Nagahama's marker on the west side of
  City Hall grounds. Three map views place Sakahogi's marker on the school
  side of the road. [Gojo relocation record](https://www.data.jma.go.jp/nara/jisin/pdf_files/j2112.pdf#page=6) · [Nagahama site plan](https://www.city.nagahama.lg.jp/cmsfiles/contents/0000000/438/n1501-3.pdf) · [Sakahogi observation map](https://www.j-risq.bosai.go.jp/report/mun/21501/R/20260502182901/0091/00001/R-20260502182901-0091-00001-GSI_OBS.png)
- **Ochi `4120243`.** Karatsu council minutes and observation maps support
  Ochi Civic Center Grounds. The map estimates straddle two lots. The receiving
  site for successor `4120244` still needs confirmation.
  [Observation map](https://www.j-risq.bosai.go.jp/report/mun/41202/R/20251125180131/0064/00001/R-20251125180131-0064-00001-GSI_OBS.png) · [Municipal site plan](https://www.city.karatsu.lg.jp/uploaded/attachment/26657.pdf)
- **Kobe Fujiwaradaiminamimachi `2810931`.** Four calibrated observation-map
  views support Fujiwaradai Elementary School Grounds. The marker is close
  enough to the street boundary that the exact address remains open.
  [Kobe Kita Ward observation map](https://www.j-risq.bosai.go.jp/report/mun/28109/R/20260502182901/0091/00001/R-20260502182901-0091-00001-GSI_OBS.png) · [Kobe City school listing](https://www.city.kobe.lg.jp/child/school/area/kouku/itiran/1533.html)

### Previous placement research checkpoint — 28 November 2026

Five stations gained published facility addresses since the previous workstream
update, and one gained a documented facility. Awaji Iwaya returned to
locality-level coverage.

| Station | Documented facility | Published Japanese address |
| --- | --- | --- |
| `4721031` | Minamihama Park Civic Plaza, Itoman | 沖縄県糸満市潮崎町1丁目1番2 |
| `4730330` | Higashi Village Office Grounds | 沖縄県国頭郡東村字平良804番地 |
| `0534834` | Kotooka Regional Center Grounds, Mitane | 秋田県山本郡三種町鹿渡字東二本柳29番地3 |
| `2820145` | Shikama Fire Station Shirahama Branch Grounds, Himeji | 兵庫県姫路市白浜町甲840番地5 |
| `0821034` | Chiyokawa Community Center Grounds, Shimotsuma | 茨城県下妻市鬼怒230番地 |

- Itoman's observation maps place the marker on the civic plaza. Higashi's
  maps place it within the village office parking loop. Mitane's relocation
  schedule and observation maps support the regional center grounds.
  [Itoman park ordinance](https://www1.g-reiki.net/itoman/reiki_honbun/q910RG00000793.html?id=j26_k1) · [Higashi road plan](https://www.vill.higashi.okinawa.jp/material/files/group/6/higashivill-mudenntyuuka.pdf#page=19) · [Mitane relocation schedule](https://www.town.mitane.akita.jp/material/files/group/3/86.pdf#page=9)
- Himeji's observation maps favor the fire branch over the neighboring high-rise,
  which shares the address. Shimotsuma's published predecessor address, city
  parcel plan, and observation maps across the 2024 relocation support the
  community center grounds. The precise mounting points remain open.
  [Himeji observation map](https://www.j-risq.bosai.go.jp/report/mun/28229/R/20260325203122/0087/00001/R-20260325203122-0087-00001-GSI_OBS.png) · [Shimotsuma parcel plan](https://www.city.shimotsuma.lg.jp/data/doc/1521164173_doc_154_0.pdf#page=9)
- **Sakai Asahimachi `0854631`.** The University of Tokyo identifies Bando Fire
  Station Sakai Branch as the host, and the archived waveform matches JMA's
  record. The current map estimates span neighboring parcels, so the exact
  address remains open. [University of Tokyo report](https://www.eri.u-tokyo.ac.jp/shuto/report/H23/3.4.3.pdf#page=11) · [JMA waveform](https://www.data.jma.go.jp/eqev/data/kyoshin/jishin/110311_tohokuchiho-taiheiyouoki/data/L3111446_58082.csv)
- **Awaji Iwaya `2822634`.** The city's parcel map places the observation
  marker west of the school property. The nearby childcare site remains a
  candidate. [Awaji parcel map](https://www.city.awaji.lg.jp/soshiki/zeimu/46858.html)
- The JSON also retains current-site evidence for Namegata Aso `0823333`,
  Kyotamba Komo `2640733`, and Fukuchi Benjo `4061033`. The Aso evidence
  confirms the predecessor at City Hall. The Komo observation maps place the
  marker north of the town hall and its proposed meter site. The Benjo maps
  place the marker across the road from the former Hojo Town Hall. All three
  current facilities and addresses remain open.

### Previous placement research checkpoint — 28 November 2026

Four saved records gained published facility addresses. Sano Kuzuu advanced
from locality-level coverage. The other three already had documented facilities.

| Station | Documented facility | Published Japanese address |
| --- | --- | --- |
| `0920434` | Kuzuu Cultural Center Grounds, Sano | 栃木県佐野市葛生東一丁目11番15号 |
| `0822535` | Hitachiomiya City Miwa Regional Center Grounds | 茨城県常陸大宮市高部5281番地の1、5278番地 |
| `4640434` | Ikarajima Community Center Grounds, Nagashima | 鹿児島県出水郡長島町鷹巣5706番地1 |
| `4640431` | Former Shishijima Community Center Grounds, Nagashima | 鹿児島県出水郡長島町獅子島689番地8 |

- Sano’s survey plan and current observation maps distinguish the cultural
  center grounds from the former branch office. The city facility list
  publishes 1-11-15. Miwa’s ordinance publishes both lots as the center’s
  address, and the council’s budget review documents the meter wiring during
  the annex relocation. The meter’s individual lot remains open.
  [Sano survey plan](https://www.city.sano.lg.jp/material/files/group/105/K3.pdf#page=1) · [Sano facility list](https://www.city.sano.lg.jp/material/files/group/18/050818b0301.pdf#page=5) · [Miwa ordinance](https://www.city.hitachiomiya.lg.jp/reiki_int/reiki_honbun/r064RG00001541.html?id=b0) · [Miwa budget review](https://www.city.hitachiomiya.lg.jp/data/doc/1557205604_doc_75_0.pdf#page=8)
- Kagoshima’s maintenance schedules name both Nagashima sensor sites. The town
  publishes Ikarajima’s facility address. Shishijima’s site is on the former
  community center grounds, where the 2026 observation maps, aerials, demolition
  record and official shelter register support 689-8. The source notes retain
  the distinction between the published grounds and the meter mounting points.
  [Kagoshima FY2026 maintenance schedule](https://www.kkj.go.jp/d/?A=a2Fnb3NoaW1hL2thZ29zaGltYV9wcmVmLzIwMjYvMjAyNjAzMDZfMDA4MjZfMDIucGRmCg%3D%3D&L=ja) · [Nagashima shelter list](https://www.town.nagashima.lg.jp/wp-content/uploads/2025/02/R0612_%E6%8C%87%E5%AE%9A%E9%81%BF%E9%9B%A3%E6%89%80.pdf) · [GSI shelter register](https://hinanmap.gsi.go.jp/hinanjocp/defaultFtpData/csv/mergeFromCity_1.csv)
- Additional evidence is saved for Yabu Hirotani `2822231`, Awaji Iwaya
  `2822634`, Toho Hoshuyama `4044831`, Karatsu Hizen `4120240`, Sakuragawa
  Makabe `0823134`, Shimotsuma Kinu `0821034` and Mitane Kado `0534834`.
  Their placement totals are unaffected.

### Previous placement research checkpoint — 28 November 2026

Four stations gained exact published facility addresses. Two already had
documented facilities. Five other stations gained documented facilities, which
brings facility-only coverage from 13 to 16 and locality-only coverage from
111 to 104. The published addresses below identify the host grounds.

| Station | Documented facility | Published Japanese address |
| --- | --- | --- |
| `4420135` | Ōita City Notsuharu Citizens’ Center and Branch Office Grounds | 大分県大分市大字野津原800番地 |
| `0822735` | Niginari Flood Control Warehouse Grounds, Chikusei | 茨城県筑西市二木成823番地2 |
| `3321538` | Mimasaka City Hall Grounds | 岡山県美作市美来1番地 |
| `2822334` | Ichijima Branch Office and Gymnasium Grounds, Tamba | 兵庫県丹波市市島町上田448番地1 |
| `4730330` | Higashi Village Office Grounds | Open |
| `0821034` | Chiyokawa Community Center and Green Park Grounds, Shimotsuma | Open |
| `0823134` | Former Makabe Elementary School and Makabe Second Gymnasium Grounds, Sakuragawa | Open |
| `0821540` | Nakago Multipurpose Hall and Community Care Center Grounds, Kitaibaraki | Open |
| `1042431` | Naganohara Town Hall and Community Center Western Approach | Open |

- Two prefectural network surveys and the city directory identify the
  Notsuharu branch at 800. Chikusei’s facility inventory identifies the former
  tax-office grounds at 823-2, where current observations place the Niginari
  station. [Notsuharu network survey](https://www.jishin.go.jp/main/chousakenkyuu/beppu_haneyama/h27/27Report_Chap3_3.pdf#page=53) · [Chikusei facility inventory](https://www.city.chikusei.lg.jp/data/doc/1770096035_doc_363_0.pdf#page=6)
- Current observations and the city design drawing place Mimasaka’s station on
  the Mirai 1 parcel. Tamba’s demolition plan directs the contractor to retain
  the Ichijima meter, and completion aerials show an enclosure consistent with
  the meter location on the same grounds. [Mimasaka design drawing](https://www.city.mimasaka.lg.jp/material/files/group/6/kihonnsekkeigaiyou.pdf#page=5) · [Tamba retention drawing](https://www.city.tamba.lg.jp/material/files/group/47/75215.pdf#page=5) · [Contractor completion photos](https://yoshizumi.co.jp/news/detail.php?id=13339)
- At Naganohara the current observations converge on the west approach. The
  town records separate lots for the access road and the town hall. The exact
  meter address remains open. [Town relocation bulletin](https://www.town.naganohara.gunma.jp/www/contents/1555982865337/files/kouhou3012.pdf) · [Land acquisition minutes](https://www.town.naganohara.gunma.jp/www/contents/1565154378519/files/H3003_T.pdf)
- New and historical observation maps corroborate Date Maekawara `0721336`
  on the branch office grounds before and after reconstruction. Misato Nango
  `4543130`, Sayo `2850130` and Shimojishima Airport `4721439` have stronger
  site evidence but still need exact addresses. At Shimojishima, the observations
  converge on the airport operations compound and adjacent records use both
  Sawada 1739 and 1739-4. [Date post-changeover observation](https://www.j-risq.bosai.go.jp/report/mun/07213/R/20241126133151/0073/00001/R-20241126133151-0073-00001-GSI_OBS.png) · [Misato parking record](https://www.pref.miyazaki.lg.jp/shinrin-keiei/kense/chotatsu/20250613085029.html) · [Shimojishima airport plan](https://www.pref.okinawa.jp/_res/projects/default_project/_page_/001/041/922/02_02_appendices_informationpackage.pdf#page=23)

### Previous placement research checkpoint — 28 November 2026

Five stations gained published facility addresses. Chubu Park and Kami
Community Plaza already had documented facilities. The other three moved
from locality-only to exact-address coverage. Misato Nango moved from
locality-only to facility-only, reducing the locality-only total by four.

| Station | Documented facility | Published Japanese address |
| --- | --- | --- |
| `0520333` | Omori Regional Office Grounds, Yokote | 秋田県横手市大森町字大中島268番地 |
| `2822933` | Chubu Park, Tatsuno | 兵庫県たつの市御津町苅屋399番地1 |
| `2836533` | Kami Community Plaza Grounds, Taka | 兵庫県多可郡多可町加美区豊部250番地 |
| `4520631` | Former Togo General Branch Office Grounds, Hyuga | 宮崎県日向市東郷町山陰丙1374番地 |
| `4520930` | Ebino City Hall Grounds | 宮崎県えびの市大字栗下1292番地 |
| `4543130` | Misato Town Nango Branch Office Grounds | Open |

- Yokote's observations put the meter in the office forecourt. The prefecture
  publishes number 268 for that parking frontage. The individual meter parcel
  remains unverified. [Prefectural site list](https://www.pref.akita.lg.jp/uploads/public/archive_0000093580_00/03%E6%A8%AA%E6%89%8B%E5%B8%82.pdf#page=3)
- Tatsuno and Taka's municipal records and current observation maps support
  the published grounds addresses. [Tatsuno facility register](https://www.city.tatsuno.lg.jp/material/files/group/4/00r7all.pdf) · [Taka site list](https://www.town.taka.lg.jp/files/user/pdf/%E3%83%9D%E3%82%B9%E3%82%BF%E3%83%BC%E6%8E%B2%E7%A4%BA%E5%A0%B4%E8%A8%AD%E7%BD%AE%E5%A0%B4%E6%89%80%E4%B8%80%E8%A6%A7%E8%A1%A8%EF%BC%88%E5%A4%9A%E5%8F%AF%E7%94%BA%EF%BC%89.pdf#page=5)
- Hyuga's address is the last documented site of `4520631` before the
  19 November handover. The receiving location for `4520632` remains open.
  At Misato Nango, the observations bracket the branch frontage across two
  cadastral lots. A site plan or installation record is needed to settle the
  address. [JMA handover notice](https://xml.kishou.go.jp/20261019_jmaxml_info.pdf) · [JMA weekly bulletin](https://www.data.jma.go.jp/eqev/data/gaikyo/weekly/zenkoku/zenkoku20261120_47.pdf#page=5) · [Misato observation map](https://www.j-risq.bosai.go.jp/report/mun/45431/R/20260728162724/0146/00001/R-20260728162724-0146-00001-GSI_OBS.png)
- Additional evidence was saved for Tenno `0521133`, Fujikoto `0534631`,
  Niginari `0822735`, Aso `0823333`, Sakai Asahimachi `0854631`, and
  two Kitakyushu stations `4010330` and `4010731`. Facility and address fields
  remain open for those seven records at this checkpoint.

### Previous placement research checkpoint — 28 November 2026

Since the previous workstream update, six stations gained exact published
addresses and three gained documented facilities. Locality-only records
fell from 124 to 115.

| Station | Documented facility | Published Japanese address |
| --- | --- | --- |
| `1124630` | Shiraoka City Hall Grounds | 埼玉県白岡市千駄野432番地 |
| `1320433` | Mitaka Central Disaster Prevention Park East Plaza | 東京都三鷹市新川六丁目37番1号 |
| `1942232` | Yamayuri Center Grounds, Dōshi | 山梨県南都留郡道志村釜之前8990番地1 |
| `2836534` | Yachiyo Community Plaza Grounds | 兵庫県多可郡多可町八千代区中野間650番地1 |
| `2836535` | Taka Town Hall Grounds | 兵庫県多可郡多可町中区中村町123番地 |
| `2850131` | Sayo Town Nanko Branch Office Grounds | 兵庫県佐用郡佐用町下徳久1004番地1 |
| `2822933` | Chubu Park, Tatsuno | Open |
| `2836533` | Kami Community Plaza and Gymnasium Grounds, Taka | Open |
| `2850130` | Sayo Town Hall and Health Center Grounds | Open |

- Post-restoration observations and the city premises plan place Shiraoka at
  the City Hall grounds. Named June 2026 reporting and the current observation
  maps place Dōshi at Yamayuri Center after the reporting relocation. The
  village ordinance gives the center's address.
  [Shiraoka premises plan](https://www.city.shiraoka.lg.jp/material/files/group/44/bessi2annnai2.pdf) · [Kōfu observatory report](https://www.data.jma.go.jp/kofu/image/jishin/eq638_2606.pdf#page=12) · [Dōshi facility ordinance](https://www1.g-reiki.net/doshi/reiki_honbun/e655RG00000339.html)
- Sayo's disaster plan and cadastral map support the Nanko Branch address.
  For station `2850130`, the town's site plan confirms the connected Town Hall
  and Health Center grounds. The meter's lot remains unverified between
  the two separately addressed buildings.
  [Sayo disaster plan annex](https://www.town.sayo.lg.jp/cms-sypher/open_imgs/info/0000028134.pdf) · [Town Hall and Health Center site plan](https://www.town.sayo.lg.jp/link/chousha/zumen.pdf)
- The JSON records narrower locality or relocation evidence for additional
  stations, including Kawabe Nakakawabe `2150331`, Hirokawa Niishiro
  `4054431`, and Kama Kamiyamada `4022737`. Their host facilities and exact
  addresses remain open.

### Previous placement research checkpoint — 28 November 2026

Since the previous workstream update, exact-address coverage rose by 12 and
facility-only coverage by one. Locality-only records fell from 137 to 124.

| Prefecture | Newly saved exact addresses |
| --- | ---: |
| Hyogo | 5 |
| Gunma | 3 |
| Akita | 2 |
| Gifu | 2 |

- **Yurihonjo Maego `0521040`.** The September 2016 reporting handover,
  branch relocation records, and current observations identify the Yuri General
  Branch Office grounds. The city lists the facility at
  `秋田県由利本荘市前郷字御伊勢下4番地1`.
  [Relocation bulletin](https://www.city.yurihonjo.lg.jp/_res/projects/default_project/_page_/001/004/807/1004807_003.pdf#page=3) · [Facility directory](https://www.city.yurihonjo.lg.jp/shisetsu/1002005/1005602/1006190.html)
- **Takayama Ichinomiya `2120333`.** The March 2000 JMA bulletin names the
  former Miya Village Hall. Historic and current records support continuity
  at the present Ichinomiya Branch Office grounds,
  `岐阜県高山市一之宮町3100番地`.
  [JMA bulletin](https://dl.ndl.go.jp/view/prepareDownload?contentNo=1&itemId=info%3Andljp%2Fpid%2F1938342#page=69) · [Facility directory](https://www.city.takayama.lg.jp/shisetsu/1004139/1000027/1001409.html)
- **Mitane Kado `0534834`.** Municipal records and current observation maps
  support the Kotooka Regional Center grounds. The exact address of the
  meter site remains open.
  [Municipal facility page](https://www.town.mitane.akita.jp/soshikikarasagasu/somuka/1/360.html) · [Observation map](https://www.j-risq.bosai.go.jp/report/mun/05348/R/20260625073031/0173/00001/R-20260625073031-0173-00001-GSI_OBS.png)

The JSON also records the narrower localities at Yurihonjo Iwatanimachi
`0521039`, Yurihonjo Higashiyuri Oikata `0521035`, and Daisen Jinguji
`0521240`. Their facilities and exact addresses remain open.

### Previous placement research checkpoint — 28 November 2026

Since the previous workstream update, exact-address coverage rose by 125 and
facility-only coverage by one. Locality-only records fell from 263 to 137.
The JSON records the evidence and precision for each station.

- **Miyaki Kitashigeyasu `4134636`.** Multiple current observation maps and
  town parking documents identify the south parking area of the town hall
  and disaster management center at `佐賀県三養基郡みやき町大字東尾737番地5`.
  This establishes the current placement after the 2017 changeover.
  [Town parking plan](https://www.town.miyaki.lg.jp/var/rev0/0027/2146/125929162544.pdf) · [Town hall address](https://www.town.miyaki.lg.jp/shokai/access.html)
- **Uruma Yonashiro Henza `4721334`.** The current observation map and
  cadastral boundary place the meter on the Yokatsu Fire Station Henza
  Substation grounds at `沖縄県うるま市与那城平安座2459番地`.
  [Observation map](https://www.j-risq.bosai.go.jp/report/mun/47213/R/20260520114651/0030/00001/R-20260520114651-0030-00001-GSI_OBS.png) · [Uruma fire service directory](https://www.city.uruma.lg.jp/2001006007/contents/2385.html)
- **Tanba-Sasayama Miyada `2822130`.** Current observation maps distinguish
  the Nishiki Senior Welfare and Day Service Center grounds at
  `兵庫県丹波篠山市宮田216番地` from the separately addressed branch office.
  [Observation map](https://www.j-risq.bosai.go.jp/report/mun/28221/R/20261108010451/0089/00001/R-20261108010451-0089-00001-GSI_OBS.png) · [City siting ordinance](https://www.city.tambasasayama.lg.jp/section/reiki_int/reiki_honbun/j700RG00000316.html)

The main locality-only queues are Gifu (30), Hyogo (27), and Akita (15).
Gifu's remaining sites need individual installation records or completed
relocation plans. In Hyogo and Akita, prioritize site plans where current
observations fall near separate properties. Verify the exact meter parcel
for the already documented facilities, including Karatsu Hizen `4120240`,
as those records become available.

### Previous placement research checkpoint — 28 November 2026

Since the preceding checkpoint, 61 stations gained an exact published address
and one gained a documented facility. The locality-only count fell from 325
to 263. The saved JSON contains the station-level evidence.

| Prefecture | Newly saved exact addresses |
| --- | ---: |
| Gifu | 32 |
| Ibaraki | 11 |
| Ōita | 8 |
| Hyogo | 7 |
| Saga | 3 |

- **Bando Yama `0822835`.** The city recorded the meter move when the former
  Sashima office was demolished. Post-move observation maps and the municipal
  site plan identify the Bando Local History Museum Muse and Sashima Library
  grounds at `茨城県坂東市山2726番地`. The meter's position within the grounds
  remains unverified. [Move notice](https://xml.kishou.go.jp/20250624_jmaxml_info.pdf) · [Municipal site plan](https://www.city.bando.lg.jp/data/doc/1496205614_doc_40_0.pdf#page=2)
- **Kawaue `2120637`.** Two current observations and property boundaries
  support the shared Kawaue General Office and Community Center grounds at
  `岐阜県中津川市川上1437番地1`. This resolves the current host left open in an
  earlier checkpoint. [City facility history](https://www.city.nakatsugawa.lg.jp/soshikikarasagasu/kawaue/local/1338.html)
- **Ōita Notsuharu `4420135`.** The survey and current observations support
  the Notsuharu Citizens' Center and Branch Office grounds. The civic
  center's listed address and the surveyed meter lot differ, so the meter's
  exact address remains open. [Installation survey](https://www.jishin.go.jp/main/chousakenkyuu/beppu_haneyama/h27/27Report_Chap3_3.pdf) · [Municipal directory](https://www.city.oita.oita.jp/o029/shisejoho/annai/1000000000335.html)
- **Locality and relocation follow-up.** Four records gained more precise
  localities: Bungotakada Mime `4420932`, Yufu Shonai Kakihara `4421335`,
  Kitaibaraki Nakago Kami-Sakurai `0821540`, and Sakuragawa Makabecho Ta
  `0823134`. Updated evidence for Shimotsuma Kinu `0821034` and Yufu
  Yufuin Kawakami `4421336` narrows the current sites to property boundaries.
  Both still need a record that identifies the occupied parcel.

### Previous placement research checkpoint — 28 November 2026

Since the preceding checkpoint, the saved batches increased exact-address
coverage by 82 and facility-only coverage by two. Locality-only records
fell from 409 to 325.

- **Mie.** Every station now has a published site address. For Inabe
  Fujiwara Ichiba `2421437`, the city's meter-circuit record and asset map
  identify the Fujiwara Community Fire Center grounds at
  `三重県いなべ市藤原町市場125番地4`. The asset map distinguishes this site from
  the former civic office. [City circuit record](https://www.city.inabe.mie.jp/_res/projects/default_project/_page_/001/014/543/r6zimuzigyouhyouka02.pdf) · [City asset map, PDF page 29](https://www.city.inabe.mie.jp/_res/projects/default_project/_page_/001/010/025/r2kaitei.pdf#page=29)
- **Saga.** Ogi `4120839` is recorded on the Oujoukan Cultural Center
  grounds at `佐賀県小城市小城町158番地4`. The Karatsu Hizen `4120240` record
  identifies the Hizen Civic Center and Cultural Hall grounds. The meter's
  exact parcel remains unverified. [Ogi facility register](https://www.city.ogi.lg.jp/main/4989.html) · [Karatsu facilities contract](https://www.city.karatsu.lg.jp/site/nyusatsu/46780.html)
- **Relocations.** Miyaki Kitashigeyasu `4134636` remains at locality
  precision. The former town hall installation is documented, but the
  current station map does not establish the lot occupied after the 2017
  changeover. Former installations for Ureshino `4120933` and Yoshinogari
  `4132732` and `4132733` are recorded as historical evidence. Their
  November 2026 successors still need current placements.
  [Miyaki field survey](https://taro.eri.u-tokyo.ac.jp/saigai/fukuoka/) · [Miyaki current station map](https://www.j-risq.bosai.go.jp/report/mun/41346/R/20261119022231/0071/00001/R-20261119022231-0071-00001-GSI_OBS.png) · [JMA successor notice](https://xml.kishou.go.jp/20261019_jmaxml_info.pdf)

### Previous placement research checkpoint — 28 November 2026

The saved batches added 24 exact published addresses since the preceding
checkpoint. Two stations already had a documented facility, and 22 had
locality-level information. The totals use those saved changes.

| Prefecture | Station IDs with newly saved addresses |
| --- | --- |
| Tokyo | `1311631`, `1311753`, `1312352` |
| Kanagawa | `1410442`, `1421631` |
| Tochigi | `0920336`, `0920532`, `0920831`, `0920932`, `0921034`, `0921634`, `0936131`, `0938431` |
| Yamanashi | `1936431` |
| Hyogo | `2821531`, `2822633` |
| Ibaraki | `0820533` |
| Mie | `2420136`, `2421632`, `2421637`, `2430331`, `2456231` |
| Gifu | `2120431`, `2120532` |

- **Shioya Tamanyu `0938431`.** The former instrument was on the old town hall
  grounds. JMA records the station's move, and the new hall's construction
  completion date matches the start of the new reporting series. The new host
  grounds are recorded at `栃木県塩谷郡塩谷町大字玉生955番地3`. The meter's
  position within the grounds remains unverified.
  [JMA relocation notice](https://xml.kishou.go.jp/20231201_jmaxml_info.pdf#page=3) · [Construction completion](https://sgec-pefcj.jp/2024/02/28/newsrelease-_shioya-shi/) · [Town address](https://www.town.shioya.tochigi.jp/info/2158)
- **Seki Itadori `2120532`.** A 2004 JMA bulletin names the former village hall.
  The continuous reporting series and Seki's merger records link it to the
  current Itadori Branch Office grounds at `岐阜県関市板取1643番地17`.
  [JMA bulletin](https://www.jma.go.jp/jma/press/0402/09c/1601yuukan.pdf#page=3) · [Seki merger records](https://www.city.seki.lg.jp/cmsfiles/contents/0000022/22949/11_bessatu.pdf#page=1)
- **Gifu locality follow-up.** JMA's archived bulletin supports Hachiman as the
  subdistrict for Seki Mugegawa `2120533`. It also identifies the former village
  halls for Nakatsugawa Kawaue `2120637` and Hirukawa `2120639`. The current
  host facilities for all three remain unverified.
  [JMA bulletin](https://www.jma.go.jp/jma/press/0402/09c/1601yuukan.pdf#page=3)

### Previous placement research checkpoint — 28 November 2026

Seven stations moved from locality-level information to an exact published
facility address since the 22 November checkpoint. Six addresses describe the
grounds that host the station. Shibuya's operator record names the main building.

| Station | Saved facility | Published Japanese address |
| --- | --- | --- |
| `1434131` Ōiso Gakkyō | Ōiso Municipal Kokufu Elementary School grounds | `神奈川県中郡大磯町月京18番1号` |
| `0748331` Hanawa | Hanawa Town Office grounds | `福島県東白川郡塙町大字塙字大町三丁目21番地` |
| `0822331` Itako Tsuji | Itako City Hall main building grounds | `茨城県潮来市辻626番地` |
| `0822733` Chikusei Kadoi | Kyowa Government Complex grounds | `茨城県筑西市門井1962番地2` |
| `0720836` Kitakata Shiokawa | Shiokawa General Branch Office grounds | `福島県喜多方市塩川町字東岡320番地1` |
| `1311332` Shibuya Udagawachō | Shibuya City Hall main building | `東京都渋谷区宇田川町1番1号` |
| `0822734` Chikusei Ebigashima | Akeno Branch Office grounds | `茨城県筑西市海老ヶ島1300番地` |

- The Ōiso SK-net point and the town's campus plan identify the elementary
  school grounds. [SK-net waveform](http://www.sknet.eri.u-tokyo.ac.jp/EVENT/2026/202611080104/KNG.OIS.html) · [Town campus plan, PDF page 8](https://www.town.oiso.kanagawa.jp/material/files/group/24/051005_2.pdf#page=8)
- Setagaya `1311231` and Arakawa `1311830` now cite the verified 8 November
  operator records. Arakawa's saved note now dates the earlier open status.
  [Setagaya SK-net record](http://www.sknet.eri.u-tokyo.ac.jp/EVENT/2026/202611080104/TKY.1120.html) · [Arakawa SK-net record](http://www.sknet.eri.u-tokyo.ac.jp/EVENT/2026/202611080104/TKY.1180.html)

### Previous placement research checkpoint — 22 November 2026

The coverage totals come from the saved batches since 21 November. Those
batches added 177 exact addresses and two facility-only records. The JSON
was verified to contain 4,360 unique station codes.

| Station | Saved facility or locality | Published Japanese address |
| --- | --- | --- |
| `0720737` Sukagawa | Sukagawa City Hall grounds | `福島県須賀川市八幡町135番地` |
| `0720433` Iwaki | Iwaki City Hall grounds | `福島県いわき市平字梅本21番地` |
| `4142535` Shiroishi Ariake | Shiroishi Community Exchange Center grounds | `佐賀県杵島郡白石町大字坂田253番地1` |
| `1110331` Ōmiya Daimon | Saitama Municipal Omiya Elementary School grounds | `埼玉県さいたま市大宮区大門町3丁目3番地` |
| `0822935` Inashiki Isatsu | Shintone District Center | `茨城県稲敷市伊佐津3239番地1` |
| `0822936` Inashiki Kessa | Inashiki City Hall Azuma Branch Office | `茨城県稲敷市結佐1545番地` |
| `0822937` Inashiki Sukazu | Sakuragawa District Center | `茨城県稲敷市須賀津208番地` |
| `3321538` Mimasaka Mirai | Mimasaka City Hall and Disaster Prevention Park grounds | Street number unverified |
| `0822535` Hitachiomiya Takabu | Miwa Regional Center grounds | Main building and south annex have different published lot numbers |
| `1223439` Minamiboso Wada | Nigaura | The mapped point is too close to a lot boundary to assign a facility address |

- The Inashiki expenditure records identify the facilities that received
  the relocated meters. The city directory publishes all three addresses.
  [FY2016 relocation record](https://www.city.inashiki.lg.jp/data/doc/1508228989_doc_140_0.pdf#page=120) · [FY2017 relocation record](https://www.city.inashiki.lg.jp/data/doc/1594112382_doc_209_0.pdf#page=130) · [Facility directory](https://www.city.inashiki.lg.jp/map.php?category=1&type=0)
- The SK-net inventory locates the Ōmiya sensor at the elementary school.
  The ward office falls outside the current JMA mapping cell.
  [SK-net Saitama inventory](http://www.sknet.eri.u-tokyo.ac.jp/OBS/obs_saitama.html) · [School address](https://omiya-e.saitama-city.ed.jp/index.html)
- Akashi's municipal plan identifies the Nakasaki and Futami fire station
  branches. Their facility names are now saved in existing exact-address
  entries `2820300` and `2820321`.
  [Akashi disaster plan, PDF page 125](https://www.city.akashi.lg.jp/documents/2009/akashibousaiplan2025.pdf#page=125)
- Setagaya `1311231` and Arakawa `1311830` already had saved addresses backed
  by the August 2024 SK-net records. Their citation updates were still pending
  at this checkpoint.

### Previous placement research checkpoint — 21 November 2026

| Station | Saved facility | Published Japanese address |
| --- | --- | --- |
| `0720132` Fukushima Goroūchimachi | Fukushima City Hall | `福島県福島市五老内町3番1号` |
| `0744430` Mishima Miyashita | Mishima Town Hall | `福島県大沼郡三島町大字宮下字宮下350` |
| `4420544` Saiki Tsurumi | Saiki City Tsurumi Regional Office | `大分県佐伯市鶴見大字地松浦2008番地6` |

- Fukushima's disaster chronicle identifies the City Hall station that
  reported on 11 March 2011. JMA's catalogue dates the current station record
  to December 2010. [City disaster chronicle](https://www.city.fukushima.fukushima.jp/material/files/group/107/15773_2.pdf)
- Mishima's February 2015 newsletter identifies the Town Hall meter as the
  source of local intensity readings. JMA lists Miyashita as the town's only
  reporting station. [Town newsletter](https://www.town.mishima.fukushima.jp/uploaded/attachment/2217.pdf)
- The Beppu–Haneyama inventory identifies Tsurumi Regional Office and its
  instrument. The office address appears in city records before and after
  the 2018 domestic-code change. JMA inspected the active station in January
  2022. [Installation inventory](https://www.jishin.go.jp/main/chousakenkyuu/beppu_haneyama/h27/27Report_Chap3_3.pdf) · [JMA inspection](https://www.data.jma.go.jp/fukuoka/gyomu/osirase/20220122_jma-mot_oita.pdf)
- Eleven open stations gained source notes on relocations, historical hosts,
  or competing sites. They are Sukagawa `0720737`, Yugawa `0742232`,
  Ōmiya `1110331`, Iga `2421637`, `2421638`, and `2421639`,
  Toba `2421132`, Kumano `2421232`, Saga Kubota `4120142`, Saga Kawasoe
  `4120144`, and Taketa Ogi `4420836`.

The three saved addresses bring the exact-address count from 3,734 to 3,737
and reduce the open queue from 620 to 617. Six remain facility-only.

#### Placement evidence subsequently saved in the JSON

- **Sukagawa `0720737` and Iwaki `0720433`.** JMA's 2021 and 2022 waveform
  files agree on each instrument's position after its 2017 move (waveform
  sites `57004` and `57048`). GSI imagery and the official city grounds
  plans place them on their respective City Hall grounds. The cities publish
  `福島県須賀川市八幡町135番地` and `福島県いわき市平字梅本21番地`.
  [JMA 2021 data](https://www.data.jma.go.jp/eqev/data/kyoshin/jishin/2102132307_fukushima-oki/index.html) · [JMA 2022 data](https://www.data.jma.go.jp/eqev/data/kyoshin/jishin/2203162336_fukushima-oki/index.html) · [Sukagawa parking plan](https://www.city.sukagawa.fukushima.jp/shisei/gaiyo/city_profile/honchosya/1002563.html) · [Sukagawa address](https://www.city.sukagawa.fukushima.jp/shisetsu/1004367/1002486.html) · [Iwaki grounds plan](https://www.city.iwaki.lg.jp/www/contents/1450321435348/simple/honntyousyayoukyusuijyun.pdf) · [Iwaki address](https://www.city.iwaki.lg.jp/www/contents/1001000001643/index.html)
- **Shiroishi Ariake `4142535`.** The 28 July 2026 JMA waveform file for
  site `91046` places the instrument inside cadastral lot Sakata 253-1.
  Shiroishi lists the former Ariake Branch Office at
  `佐賀県杵島郡白石町大字坂田253番地1`. The JSON now records the current
  facility as Shiroishi Community Exchange Center grounds. The town's
  ordinance confirms the lot. [Town ordinance](https://www.town.shiroishi.lg.jp/reiki/reiki_honbun/r080RG00000442.html)
  [JMA waveform](https://www.data.jma.go.jp/eqev/data/kyoshin/jishin/2607281627_kumamoto/data/acc20260728000191046.csv) · [Cadastral polygons](https://www.geospatial.jp/ckan/dataset/aigid-moj-41425) · [Town facility listing](https://www.town.shiroishi.lg.jp/jyuumin/shisetsu/_1620.html)

### Previous placement research checkpoint — 14 November 2026

- **Ōita Prefecture.** Table 3.3.4-1 of the FY2015 Beppu–Haneyama fault-zone
  report gives installation sites and reporting labels. The JMA historical
  catalogue and independently published facility addresses support 21 new
  exact-address records. Examples include Nakatsu City Hall (`4420334`,
  `大分県中津市豊田町14番地3`), Saganoseki Civic Center (`4420133`,
  `大分県大分市大字佐賀関1407番地の27`), and Kitsuki City Hall (`4421032`,
  `大分県杵築市大字杵築377番地1`). Tsukumi Miyamotochō (`4420732`) records the
  operating City Hall in Miyamotochō. Recheck the meter after the new hall's
  scheduled opening on 4 January 2027.
  [Installation inventory](https://www.jishin.go.jp/main/chousakenkyuu/beppu_haneyama/h27/27Report_Chap3_3.pdf) · [JMA historical catalogue](https://www.data.jma.go.jp/eqev/data/bulletin/data/shindo/code_p.zip) · [Tsukumi construction updates](https://www.city.tsukumi.oita.jp/site/tyousyakennsetsu/)
- **Source notes for 13 open Ōita stations.** The JSON records the historical
  installation sites and where the address or reporting record changed. At
  Yufuin Kawakami (`4421336`), JMA's reporting handover coincided with the
  office's temporary move to Kawakami 3758-1 on 12 February 2019. Office
  functions returned to the original site at 3738-1 in 2021. The current meter
  site still needs confirmation.
  [2019 city newsletter](https://www.city.yufu.oita.jp/wp-content/uploads/2019/02/vol161.pdf) · [2021 office relocation notice](https://www.city.yufu.oita.jp/newly/yufuintyousyaiten)

This checkpoint adds 21 exact addresses and reduces the open queue from 641 to
620. Six stations still have a documented facility without a verified address.

### Previous placement research checkpoint — 14 November 2026

- **Yashio Chuo `1123431`.** The University of Tokyo Earthquake Research
  Institute's SK-net inventory names Yashio City Hall as the installation site
  for `SIT.034`. Yashio City's newsletter announced the meter transfer, and
  JMA's December 2023 notice lists the relocation from `1123430` to `1123431`,
  effective 10 January 2024. JMA reported an observation under the Yashio Chuo
  label on 28 January 2024. The city's access guide publishes the hall address
  as `埼玉県八潮市中央一丁目2番地1`, now recorded in the JSON. The meter's position
  within the grounds remains unverified.
  [SK-net inventory](http://www.sknet.eri.u-tokyo.ac.jp/OBS/obs_saitama.html) · [City newsletter](https://www.city.yashio.lg.jp/shisei/koho_kocho/kohoyashio/r5/kohoyashio0512.files/yashio_12P1-P6.pdf) · [JMA relocation notice](https://xml.kishou.go.jp/20231201_jmaxml_info.pdf) · [City Hall access guide](https://www.city.yashio.lg.jp/kurashi/shisetsuguide/shisetsuannai/access.html)

This checkpoint adds one exact address and reduces the open queue from 642 to
641. The facility-only count remains six.

### Previous placement research checkpoint — 14 November 2026

- **Kobe Tarumi Oiden `2810831`.** Kobe Shimbun identified the prefectural meter
  at Higashitarumi Elementary School as the sole station to record intensity 1
  during the 3 May 2023 Osaka Bay earthquake. The Kobe Local Meteorological
  Office's earthquake table names Oiden as the sole intensity-1 station for
  that event. Kobe's facility directory gives the school address as
  `兵庫県神戸市垂水区王居殿2丁目5番25号`. The exact address is recorded in the
  JSON. The meter's position within the school grounds remains unverified.
  [Kobe Shimbun](https://www.kobe-np.co.jp/news/sougou/202305/0016343297.shtml) · [Earthquake table](https://www.data.jma.go.jp/kobe-c/observation-results/kankoubutsu/jishin-pdf/2023_12.pdf) · [Kobe facility directory](https://www.city.kobe.lg.jp/documents/7632/20251024153713.pdf)
- **Himeji Kōdera-chō Nakaya `2820136`, Minamiawaji Hirota `2822430`, and Awaji
  Iwaya `2822634`.** The JSON records the March 2012 Nakaya relocation, the
  2013 Hirota field inspection map near the Hatsuo River, and the Iwaya Office
  move to the Iwaya Health Center shortly before the December 2013 station
  handover. The host facilities for these three stations remain unverified.

This checkpoint adds one exact address and reduces the open queue from 643 to
642. The facility-only count remains six.

### Previous placement research checkpoint — 14 November 2026

- **Katō Tenjin `2822833`.** Katō City explicitly identifies the Katō Fire
  Station Tojo Branch as the meter site. The city's 2025 disaster-plan appendix,
  the fire authority's 2025 annual report and building records, and the
  prefecture's FY2024 annual report agree on `兵庫県加東市天神123番地`. The
  city's December 2021 general directory lists 129 for the same branch. The
  confirmed host address moves one station from facility-only to exact address
  and leaves the open queue at 643. The meter's position within the site remains
  unverified. [City meter list](https://www.city.kato.lg.jp/kakukanogoannai/soumuzaiseibu/bosaika/bosai001/14915.html) · [City disaster-plan appendix](https://www.city.kato.lg.jp/material/files/group/16/shiryou6.pdf) · [Fire authority annual report](https://kitaharima119.net/home/content/files/nenpo/r07_nenpo.pdf)
- **Ōyamazaki Enmyōji `2630331` and Kyōtamba Komo `2640733`.** The Ōyamazaki
  hazard map from 2026 marks the town hall. JMA dates the same-name reporting
  handover to 4 August 2025, and the replacement meter site remains open. The
  Kyōtamba town hall plans mark a provisional meter position in the disaster
  prevention plaza. Council minutes record the building inspection, and JMA
  dates the same-name handover to 1 December 2021. A completed installation
  record is still needed. [Ōyamazaki hazard map](https://www.town.oyamazaki.kyoto.jp/material/files/group/32/haza-domap32-33.pdf) · [Kyōtamba electrical drawing](https://www.town.kyotamba.kyoto.jp/material/files/group/3/zumen9.pdf) · [Kyōtamba council minutes](https://www.town.kyotamba.kyoto.jp/material/files/group/18/R030831kaigi.pdf) · [JMA historical catalogue](https://www.data.jma.go.jp/eqev/data/bulletin/data/shindo/code_p.zip)
- **Itami Senzō `2820731` and Inagawa Yuda `2830130`.** Itami records place
  the 1999 meter in the City Hall basement and specify reinstatement at the
  same spot during the rebuild. The installation serving the reporting code
  introduced on 25 January 2023 remains unverified. JMA locates Inagawa's
  predecessor at the site now listed as Fire Headquarters, and the fire service
  records a separate town-owned meter moving to the North Branch in 1996. The
  placement serving the local-government code introduced on 15 October 1998
  remains open. [Itami fire chronology](https://www.city.itami.lg.jp/material/files/group/79/R6hazimeni.pdf) · [Itami design](https://www.city.itami.lg.jp/material/files/group/119/shiryo6-8.pdf) · [JMA site list](https://www.data.jma.go.jp/eqev/data/kyoshin/jma-shindo.html) · [Inagawa fire chronology](https://www.town.inagawa.lg.jp/material/files/group/41/reiwa6nennban.pdf) · [JMA historical catalogue](https://www.data.jma.go.jp/eqev/data/bulletin/data/shindo/code_p.zip)

### Earlier placement research checkpoint — 14 November 2026

- Shimotsuma Kinu returned to the open queue, reducing the exact-address count
  by one at this checkpoint.
- **Date Ryōzen `0721337`.** Date City’s meter relocation drawings (PDF pages
  38–40) identify Ryōzen Central Exchange Hall grounds as the receiving site.
  The plans place the meter beside the new branch building. The city publishes
  Nishiura 17 for the hall grounds and Nishiura 17-4 for the branch building.
  The JSON now names the hall grounds and retains JMA’s published Nishiura 17
  address. JMA’s historical catalogue records the reporting handover on
  18 December 2025. [Relocation drawings](https://www.city.fukushima-date.lg.jp/uploaded/attachment/72771.pdf) · [JMA address table](https://xml.kishou.go.jp/20260212_jmaxml_info.pdf)
- **Scheduled JMA code changes.** JMA’s 19 October notice lists a code-table
  change at noon JST on 19 November 2026. Seven existing JSON rows now record
  their successor codes: Tokyo Fuchū Kotobukichō `1320631` → Miyanishichō
  `1320632`, Nanto Inami `1621034` → Kitagawa `1621038`, Karatsu Ōchi
  `4120243` → `4120244`, Ureshino Shimojuku Otsu `4120933` → `4120934`,
  Yoshinogari Mitagawa `4132732` → `4132734` and Higashisefuri `4132733` →
  `4132735`, and Hyūga Yamage `4520631` → `4520632`. The recorded Fuchū and
  Nanto addresses apply to the existing codes. The notice identifies the
  successor codes and reporting localities. It gives no receiving addresses
  for these seven moves. [JMA notice, PDF pages 1 and 3](https://xml.kishou.go.jp/20261019_jmaxml_info.pdf)
- **Fukushima leads.** The 2011 field survey places the earlier Iwaki Taira
  Umemoto `0720433` meter at City Hall. The latest same-name reporting handover
  was 20 June 2017, and the site after that handover remains open. Ōkuma
  Ōgawara `0754531` began reporting on 27 May 2019, 20 days after the new Town
  Hall opened. Fukushima Gorōuchimachi `0720132` began reporting on 27 December
  2010, around the time of the City Hall rebuild. Both municipal hall leads still
  need meter installation evidence. The published Fukushima network renewal
  notice covers 85 sites. The site schedule is still to be recovered.
  [Iwaki field survey](https://www.nilim.go.jp/lab/bcg/siryou/tnn/tnn0674pdf/ks067408.pdf) · [JMA historical catalogue](https://www.data.jma.go.jp/eqev/data/bulletin/data/shindo/code_p.zip) · [Fukushima tender notice](https://www.pref.fukushima.lg.jp/uploaded/attachment/646499.pdf)
- **Other leads saved in the JSON.** Dōshi Kamano-mae `1942232` is used to
  trigger inspections at Dōshi Dam, whose operator confirms there is no meter
  on the dam site. Fujikawaguchiko Katsuyama `1943034` was reporting by 2001,
  and town records distinguish the former village hall from Katsuyama Fureai
  Center. Kyōtamba Komo `2640733` has a new-town-hall drawing showing a planned
  meter. Gojō Okaguchi `2920734` followed a station at the former City Hall,
  and its reporting handover preceded the new hall opening by five days. All
  four still need a record confirming the meter’s physical placement.
- **Next sources.** Recover station-address tables for the JMA November
  change, and check Nagasaki’s FY2026 inspection specifications, Kagoshima’s
  maintenance site appendix, and Okinawa’s FY2026 procurement attachments for
  station-by-station installation lists.
  [Nagasaki procurement](https://www.pref.nagasaki.jp/nyusatsu-docs/50709.html) · [Kagoshima FY2024 specifications](https://www.kkj.go.jp/d/?A=a2Fnb3NoaW1hL2thZ29zaGltYV9wcmVmLzIwMjQvMjAyNDAzMDhfMDA2MjVfMDMucGRmCg%3D%3D&L=ja) · [Okinawa procurement](https://www.pref.okinawa.jp/shigoto/nyusatsukeiyaku/1015342/1025066/1037591/1041409.html)

### Placement research checkpoint — 8 November 2026

- **Shimotsuma Kinu `0821034`.** JMA's published address at Chiyokawa
  Community Center, Kinu 230, applies to predecessor `0821032`. JMA's
  historical catalogue dates the reporting change to 17 September 2024.
  The current meter's facility and address remain open.
- **Numata Tone `1020634`.** JMA dates the reporting change to 29 January
  2025, after the Tone District Community Center opened. The municipal
  construction and opening records leave the receiving meter site open.
- **Karatsu Ōchi `4120243`.** JMA dates the reporting change to 12 July 2024,
  before the documented office move to the Ōchi Civic Center annex. The
  meter's receiving site remains open.

[JMA historical catalogue](https://www.data.jma.go.jp/eqev/data/bulletin/data/shindo/code_p.zip)

### Earlier continuation checkpoint — 8 November 2026

- **Aizuwakamatsu Higashisakaemachi `0720234`.** The city's site plan shows
  the meter on the main City Hall grounds. The completion bulletin gives
  the facility address as Higashisakaemachi 3-46. JMA's historical catalogue
  records the reporting switch from temporary Otemachi to Higashisakaemachi
  on 30 April 2025.
  [City site plan](https://www.city.aizuwakamatsu.fukushima.jp/docs/2018052500025/file_contents/R4jissisekkeisetumei.pdf),
  [City completion bulletin](https://www.city.aizuwakamatsu.fukushima.jp/docs/2016062800043/file_contents/02gbkurashikenko.pdf),
  [JMA station change notice](https://xml.kishou.go.jp/20250624_jmaxml_info.pdf)
- **Futtsu Shimoiino `1222631`.** A city works notice confirms the existing
  address, Futtsu City Hall Main Building, Shimoiino 2443, and records the
  replacement meter entering service on 18 September 2026.
  [City works notice](https://www.city.futtsu.lg.jp/0000008657.html)
- **Date Maekawara `0721336` and Nichinan Kitagō Gōnohara `4520437`.** The
  JSON now records Maekawara's 10 September 2024 changeover during the
  municipal relocation contract and Gōnohara's 10 January 2024 reporting
  start after a gap of more than three years. Both receiving sites remain
  open. Seek Maekawara's completed relocation record and an installation
  record for Gōnohara's 2024 reporting point.
  [JMA Maekawara change notice](https://xml.kishou.go.jp/20241021_jmaxml_info.pdf),
  [JMA Gōnohara change notice](https://xml.kishou.go.jp/20231201_jmaxml_info.pdf),
  [JMA historical catalogue](https://www.data.jma.go.jp/eqev/data/bulletin/data/shindo/code_p.zip)
- **Nikkō Ashio Tsudo `0920635`.** The JSON now identifies the shared Ashio
  Administrative Center and Fire Substation site. JMA's historical catalogue
  dates the reporting change to the same day the city moved both offices to
  the site. The city lists Tsudo 8-2 for the administrative center and Tsudo
  8-1 for the fire substation. The meter's street number remains unverified.
  [JMA historical catalogue](https://www.data.jma.go.jp/eqev/data/bulletin/data/shindo/code_p.zip),
  [City relocation notice](https://www.city.nikko.lg.jp/material/files/group/3/201308p022-035.pdf),
  [Administrative center facility card](https://www.city.nikko.lg.jp/material/files/group/7/01shisetsukarute.pdf),
  [Fire substation facility card](https://www.city.nikko.lg.jp/material/files/group/7/16shisetsukarute.pdf)
- **Nikkō Miyukicho `0920637`, Shioya Tamanyu `0938431`, and Nagahama
  Yahatahigashicho `2520340`.** Saved the JMA reporting changes and municipal
  office relocation dates in the JSON. The records do not identify the
  receiving meter sites, so all three remain open.
- **Asakura Amagi `4022833`.** Added independent JMA confirmation of the
  already-recorded Asakura City Hall address, Amagi 232-1. The exact-address
  count is unchanged.
  [JMA station change notice](https://www.jma.go.jp/bosai/oshirase/dokujioshirase_pdf/JPSP/20260217061734_0_Z__J_JPSP_20260217061600_MET_INF_Jdokujioshirase32_NJ000n00_image.pdf)
- **Iga Shijūkumachi `2421637`.** JMA's historical catalogue dates the
  reporting change to 12 March 2019. The city opened its new hall on
  4 January 2019. The meter's receiving facility remains open.
  [JMA historical catalogue](https://www.data.jma.go.jp/eqev/data/bulletin/data/shindo/code_p.zip),
  [Iga City bulletin](https://www.city.iga.lg.jp/cmsfiles/contents/0000006/6232/001-009.pdf)
- **Saga network.** The FY2026 maintenance appendix identifies a measuring
  sensor at the already-addressed Morodomi station. It distinguishes other
  network equipment from measuring sensors, so the listed equipment sites
  did not resolve additional placements.
  [Saga maintenance appendix](https://www.pref.saga.lg.jp/kiji003118535/3_118535_up_31abmgvh.pdf)

### Kisarazu, Tochigi and Kōfu checkpoint — 8 November 2026

- **Kisarazu Fujimi `1220631`.** The JSON records the Kisarazu City Hall
  Ekimae Office at `千葉県木更津市富士見1丁目2番1号`.
- **Tochigi and Sano.** Four saved placements are Tochigi City Hall
  (`0920335`, `万町9番25号`), its Tsuga General Branch (`0920337`,
  `都賀町原宿573番地`), Sano City Hall (`0920435`, `高砂町1番地`), and
  Sano’s Tanuma Administrative Center (`0920436`, `田沼町974-3`).
  Kuzuu (`0920434`) remains open. The station’s 2013 reporting change falls
  between the city office’s move to temporary premises and the opening of
  its permanent replacement.
- **Kōfu.** The city’s bid results identify the seismometer relocation as
  part of construction of the Kamikuishiki Office (`1920133`,
  `山梨県甲府市古関町1158番地`). For the Nakamichi Branch (`1920134`,
  `山梨県甲府市下曽根町1070番地3`), the historical prefectural network diagram
  names the branch and the city’s documented move to the community center
  aligns with JMA’s reporting change the following day. The diagram text
  was available through a search index, and recovery of the original PDF
  remains open.
  [Kōfu bid results](https://www.city.kofu.yamanashi.jp/keyaku/business/nyusatsu/koji/documents/h213k.pdf),
  [city implementation plan](https://www.city.kofu.yamanashi.jp/zaise/shise/shisaku/sogo/documents/10_12_zentai.pdf),
  [JMA historical catalogue](https://www.data.jma.go.jp/eqev/data/bulletin/data/shindo/code_p.zip)
- Since the preceding documentation checkpoint, exact-address coverage rose
  by nine, facility-only coverage rose by one, and the remaining queue fell
  by ten. The totals were carried forward from saved progress.

### Kakamigahara and Shizuoka checkpoint — 8 November 2026

- **Kakamigahara Naka Sakuramachi `2121333`.** City accounts document meter
  reinstallation with wiring for the rebuilt Kakamigahara City Hall. The
  city guide gives the address as `岐阜県各務原市那加桜町1丁目69番地`, and JMA’s
  catalogue dates the current reporting point to 10 January 2024.
  [City accounts](https://www.city.kakamigahara.lg.jp/_res/projects/default_project/_page_/001/008/054/r5_kessannninntei.pdf),
  [City Hall guide](https://www.city.kakamigahara.lg.jp/_res/projects/default_project/_page_/001/017/371/okuyamibook202510.pdf)
- **Shinjō Sumiyoshimachi `0620531`.** Corrected the address to Shinjō City
  Hall’s Second Building at `山形県新庄市住吉町3番1号`. The 2018 council record
  identifies the receiving grounds, and JMA records the reporting change on
  21 November 2018.
  [Council record](https://www.city.shinjo.yamagata.jp/s015/030/010/030/h30_09teireikai.pdf),
  [City Hall address](https://www.city.shinjo.yamagata.jp/s013/020/080/20150225184126.html)
- **Bandō Yama `0822835`.** The city’s final accounts and JMA reporting history
  establish the move within Yama in March 2025. The former Sashima office at
  `山2730` is recorded as historical, and the receiving facility and address
  are open.
  [City accounts](https://www.city.bando.lg.jp/data/doc/1758090097_doc_14_0.pdf),
  [JMA station-code notice](https://xml.kishou.go.jp/20250624_jmaxml_info.pdf)
- **Yaese Gushikami `4736232` and Kochinda `4736233`.** Added provenance for
  the March 2016 reporting changes and a town budget item for one meter move.
  The budget gives neither the meter identity nor the destination. Both hosts
  remain open.
  [Town budget](https://www.town.yaese.lg.jp/docs/2014030300014/file_contents/H27-5hosei2.pdf),
  [prefectural specification](https://www.pref.okinawa.jp/_res/projects/default_project/_page_/001/041/409/03shiyousyo.pdf)
- **Shizuoka follow-up.** The saved corrections include Shimizu Town Fire
  Station at `堂庭212番地1`, Subashiri Community Center at `須走267番地6`, and
  the current address for the Yaizu Ishizu host at `石津一丁目6番1号`.
  [Prefectural station table](https://www.pref.shizuoka.jp/_res/projects/default_project/_page_/001/073/519/kikikanri-r7-2.pdf),
  [prefectural land-use register](https://www.pref.shizuoka.jp/_res/projects/default_project/_page_/001/029/862/5.pdf)
- Coverage is unchanged from the preceding checkpoint. The Kakamigahara
  addition offsets the Bandō downgrade. The Shizuoka follow-up restored an
  already-counted address and corrected existing records.
- **Next lead.** Miyakojima council proceedings name the Shimojishima Airport
  management office grounds as a proposed meter destination. Seek a completion
  record or installation inventory that ties the site to station `4721439`.
  [Council proceedings](https://www.city.miyakojima.lg.jp/gyosei/gikai/files/syuuseui.pdf)

### Yoro and Okinawa continuation checkpoint — 8 November 2026

- **Yoro Island `4652534`.** The prefecture’s FY2024 maintenance schedule
  places the meter on the Yoro Assembly Hall grounds. Municipal facility
  records and the public-phone listing connect the hall to Setouchi Town Yoro
  Island Community Center. The town ordinance gives its address as
  `鹿児島県大島郡瀬戸内町大字与路字村内原383番地`.
  [Maintenance schedule](https://www.kkj.go.jp/d/?A=a2Fnb3NoaW1hL2thZ29zaGltYV9wcmVmLzIwMjQvMjAyNDAzMDhfMDA2MjVfMDMucGRmCg%3D%3D&L=ja),
  [town ordinance](https://www.town.setouchi.lg.jp/reiki/reiki_honbun/q787RG00000258.html)
- **Okinawa.** Table 10-1 of the prefecture’s September 2026 network upgrade
  specification and supporting local records establish five host sites:
  Uruma City Hall Ishikawa Branch (`4721333`, 石川石崎1-1), Yokatsu Fire
  Station (`4721336`, 勝連平安名1435), the former Sashiki Town Hall site
  (`4721533`, 佐敷字佐敷56), the former Osato Branch (`4721534`, 大里字仲間807),
  and the former Shimoji Branch (`4721435`, 下地字上地472番地39). JMA and Uruma
  relocation records resolve the conflicting legacy labels for Katsuren
  Henna. Yonashiro Henza (`4721334`) remains without a verified host.
  [Prefectural specification](https://www.pref.okinawa.jp/_res/projects/default_project/_page_/001/041/409/03shiyousyo.pdf),
  [JMA relocation notice](https://xml.kishou.go.jp/20191015_jmaxml_info.pdf),
  [Uruma fire service report](https://www.city.uruma.lg.jp/documents/2391/2025syoubounenpou02.pdf)
- **Source notes.** The JSON also records the latest evidence for Shishijima
  and Ikarajima’s former community center grounds and the two Yoshinogari
  reporting points. Their placement classifications stay as recorded. Seek
  Okinawa’s FY2026 maintenance attachment `07_bessi1_kasyoitiran_R8dshindo.pdf`
  for sites missing from the September specification. The tender index lists
  the filename, and the prefecture’s two original bundles returned 404.
- Yoro moved from facility-only to exact address, and the five Okinawa sites
  moved from needing a facility or address to exact address. Coverage rose
  from 3,695 to 3,701 exact addresses, facility-only fell from six to five, and
  stations needing a facility or address fell from 659 to 654.

### Previous continuation checkpoint — 8 November 2026

- **Tsuchiura Fujisawa `0820333`.** The JSON records Tsuchiura City Health
  Center, Niihari Branch (`土浦市保健センター新治分室`), at `茨城県土浦市藤沢990番地`.
  The city’s fiscal 2017 project results record the completed meter move onto
  the branch grounds. The facility directory publishes the address. The
  December 2025 facilities plan discusses future service changes and identifies
  no completed meter move. [Project results](https://www.city.tsuchiura.lg.jp/data/doc/1553822969_doc_5_4.pdf),
  [facility directory](https://www.city.tsuchiura.lg.jp/kurashi-tetsuzuki/kokyoshisetsu/kenko-fukushi-shisetsu/page001210.html)
- **Yonabaru Ueyonabaru `4734833`.** The JSON records Yonabaru Town Hall
  (`与那原町役場`) at `沖縄県島尻郡与那原町字上与那原16番地`. The town’s fiscal
  2021 budget specifies the meter move to the new hall, the final accounts
  record spending on the relocation project, and JMA’s September 2021 table
  records the station-code change. [Town budget](https://www.town.yonabaru.okinawa.jp/uploaded/attachment/263.pdf),
  [budget summary](https://www.town.yonabaru.okinawa.jp/uploaded/attachment/195.pdf),
  [JMA relocation table](https://xml.kishou.go.jp/20210928_jmaxml_info.pdf),
  [town hall address](https://www.town.yonabaru.okinawa.jp/map/map3.html)
- **Ōkawa Sakemi `4021230`.** Saved provenance from the original field report,
  the national report, the research table identifying the point as `OSM`, and
  the 2025 prefectural maintenance award. Figure 7 locates the historical
  observation point at map scale. The reports give no facility or parcel
  identifier, and the award contains no installation schedule. Seek the
  prefectural site inventory or maintenance specification.
  [National report](https://www.jma.go.jp/jma/kishou/books/saigaiji/saigaiji_2016/saigaiji_201601.pdf),
  [maintenance award](https://www.pref.fukuoka.lg.jp/uploaded/life/795674_62712686_misc.pdf)
- **Tsuchiura Tanaka `0820332`.** JMA’s historical bulletin catalogue dates the
  end of the Shimotakatsu entry and start of the Tanaka entry to noon on
  22 February 2016. The city records its Fire Headquarters move to Tanaka-machi
  in March 2016. The reviewed records leave the meter host unverified. This
  search made no JSON placement change. [JMA historical catalogue](https://www.data.jma.go.jp/eqev/data/bulletin/data/shindo/code_p.zip),
  [city fire service profile](https://www.city.tsuchiura.lg.jp/data/doc/1641974583_doc_49_0.pdf)
- Coverage advances by two saved placements. Exact addresses rise from 3,693 to
  3,695, municipality/ward records fall from 667 to 665, and records still
  needing a facility or exact address fall from 661 to 659. Six remain
  facility-only. Cumulative promotions rise from 225 to 227. The guarded script
  total stays at 97 (82 placement and 15 provenance-only). Totals were carried
  forward by arithmetic.

### Earlier continuation checkpoint — 8 November 2026

- **Hashima `2120932`.** The JSON now records the completed March 2024 relocation
  and the gap in evidence for its destination. The city notice records restored
  reporting on 27 March. The FY2023 administrative report records the relocation
  expenditure. Neither source identifies the completed installation site. The
  applied `record_hashima_completed_move_destination_gap.mjs` saved provenance
  only. This adds one script (96 + 1 = 97), for 82 placement and 15 provenance-only
  scripts. Coverage and the 225 cumulative promotions carry forward without a
  recount. [City relocation notice](https://www.city.hashima.lg.jp/5434.html)
- **Kitakyushu.** Visually inspected the April 2026 appendix contents and chapter 3
  PDF pages 8–21 (printed pages 100–113). Printed pages 100–112 cover earthquake
  and tsunami warnings and contain no station placement inventory. Printed page
  113 begins wired communications. The review covered these pages only and yielded
  no placement changes. [Appendix contents](https://www.city.kitakyushu.lg.jp/files/001220478.pdf),
  [chapter 3](https://www.city.kitakyushu.lg.jp/files/001223703.pdf)
- **Fukuoka.** The original 2016 JMA field report and national disaster report
  identify Ōkawa Sakemi (`4021230`) as a survey site. The later map and caption
  findings are recorded above.
  [Fukuoka field report](https://www.jma-net.go.jp/fukuoka/gyomu/osirase/houdou20160506_houkoku.pdf),
  [national disaster report](https://www.jma.go.jp/jma/kishou/books/saigaiji/saigaiji_2016/saigaiji_201601.pdf)

### Previous continuation checkpoint — 17 October 2026

Two hundred and twenty-five completed JSON-only promotions against the previously
compared HEAD baseline. Since the previous documentation checkpoint, two guarded
scripts have been applied: Ohtawara Honcho's exact host-site address with
Yuzukami's provenance qualification, and Fujisato's provenance-only plan recovery.
Coverage advances by arithmetic only: 3,692 + 1 = 3,693 exact addresses;
668 - 1 = 667 municipality/ward records; the six facility-only records are
unchanged (a subset of those 667); 662 - 1 = 661 still without either a facility
or exact address. Promotions advance 224 + 1 = 225. Scripts advance 94 + 2 = 96:
81 + 1 = 82 placement and 13 + 1 = 14 provenance-only. None should be rerun.
There was no coverage recount or new whole-dataset recertification for this
documentation update. All 4,360 English names remain resolved; placement gaps
are not unresolved English names. Hommachi's saved address and the preceding Kawasato address
and three Miyazaki historical/current-address qualifications remain saved;
the latter leave all three placements unassigned. The Oita Maizurumachi
continuity qualification and Tokai completed-move-without-destination notes remain
saved without placement assignments.
The preceding checkpoint's 16 Saitama exact-address additions remain saved:
eight town/branch hosts, seven fire/branch hosts and Higashichichibu's existing
village office, alongside Yashio's planned-transfer provenance.
The earlier 68-address Tokyo/Saitama batch
and formerly pending ten-station Tokyo script are already applied and included.
Mimasaka's earlier relocation/planned-host provenance remains unchanged and does
not establish a completed installation.
The first 37 are listed below;
the subsequent Yokohama, Tokyo, and latest municipal batches follow the table.

### Newly saved placement and provenance — Ohtawara and Fujisato

- **Honcho `0921033`: Ohtawara City Hall, Main Building's host-site address saved.**
  The city-published [13 June 2023 comprehensive education meeting record](https://www.city.ohtawara.tochigi.jp/docs/2015070300033/file_contents/R0506sougoukyouiku.pdf),
  complete PDF pages 1, 3 and 4, identifies city-history natural-science committee
  lecturer 伴敦志 and explicitly discusses intensity measured at the main hall
  (本庁でとった震度). Page 4 was rendered and visually inspected.
  The independent [municipal major-facility directory](https://www.city.ohtawara.tochigi.jp/docs/2013082774873/),
  published 1 April 2026, gives **栃木県大田原市本町1丁目4番1号**.
  Saved facility: **大田原市役所本庁舎 / Ohtawara City Hall, Main Building**.
  This is dated city-published researcher testimony plus a published host-site
  address, not an equipment inventory, enclosure survey, source-printed
  seven-digit crosswalk or fresh 2026 instrument inspection. The testimony does
  not date the underlying measurements or certify continuous sensor retention
  through reconstruction. Approved name **Honcho** is unchanged.
- **Yuzukami `0921034`: provenance only, placement unchanged.** The same lecturer's
  installation explanation is conjectural (設置したのかと思います).
  The published branch address at 湯津上5番地1081 is not sufficient by itself.
  Facility/address fields remain blank and municipality/ward precision remains.
  For both Ohtawara records, the FY2019 annual report's 391 pages were fully
  native-text searched; PDF pages 70–71 were read and page 71 visually inspected.
  Its 410,400-yen bollard-work item gives no host, work-site address or station
  association. The current main plan (218 pages) and appendix (211 pages) were
  fully native-text searched without individual host evidence. The BCP's
  January 2019 hall opening is office context, not a sensor-transfer certificate.
  These text searches are not complete whole-volume visual/OCR examinations.
- **Fujikoto `0534631`: recovered-plan provenance only.** Following the live
  organization index recovered Fujisato's [current plan page](https://www.town.fujisato.akita.jp/town/soshiki/c52/bousaianzenshitsu/517)
  rather than retrying the obsolete `c54/syobo-bosai/bousai/517` 404.
  Linked R7 volumes ① (92 pages), ② (84), ④ (38), ⑤ (31), and ⑦ (75) were
  fully searched as whitespace-normalized native text. Volume ⑤ PDF page 16 /
  printed 304 describes generic early-warning detection; appendix PDF page 9
  is a generic intensity-scale table. No individual host was recovered.
  This is not a whole-volume visual/OCR negative; general-response latter
  part ③ remains unsearched. The former contact address 藤琴字藤琴8 and the
  separate KiK-net station are not this municipal meter's placement evidence.
  Facility/address fields, locality precision and approved name remain unchanged.

Applied once during research, not rerun for this documentation request:
`tools/station_names/update_ohtawara_honcho_recorded_measurement_host.mjs` and
`tools/station_names/record_fujisato_recovered_current_plan_host_gap.mjs`.
The former changes Honcho's placement/provenance and Yuzukami's provenance; the
latter changes only Fujikoto's notes/source URLs. Guarded research checks
preserved all other records, names, coordinates, order and previous provenance,
with zero address/precision mismatches. Selected saved rows were reopened for
this documentation update; no coverage recount or update script was run.

### Previously saved placements and provenance — Senju, Akabane and three host gaps

- **Senju Nakaicho `1312153`: exact host-site address saved.** The dated
  [SK-net fire-department installation inventory](http://www.sknet.eri.u-tokyo.ac.jp/OBS/obs_shobo.html),
  heading 11 January 2022, names 千住消防署 for TFD `0139080`.
  The [current metropolitan directory](https://www.metro.tokyo.lg.jp/tosei/iken-sodan/sodan/kesatsu)
  independently publishes **東京都足立区千住中居町9-14**, telephone
  03-3882-0119. The [2009 assembly record](https://www.gikai.metro.tokyo.lg.jp/record/police-fire-fighting/2009-10.html)
  describes the different parcel and planned office opening on 26 February
  2010; that date is not asserted as a sensor-transfer date. The individual
  2022 host inventory postdates that move, unlike the earlier 2005 newsletter.
  Its former identifier before 21 February 2012 is not a physical-transfer date.
  This is a dated named-host/site association, not an enclosure survey,
  source-printed seven-digit crosswalk or fresh 2026 instrument inspection.
  Approved name **Senju Nakaicho** is unchanged.
- **Akabaneminami `1311753`: facility identity only saved.** The same inventory
  explicitly names **赤羽消防署 / Akabane Fire Station** for TFD `0139170`
  and former TFD `015`, with equipment notes from March 2018 and through
  February 2018 respectively. Complete selected rows/headings were read.
  Kita's [20 February 2020 newsletter](https://www.city.kita.lg.jp/_res/projects/default_project/_page_/001/013/921/020220.pdf),
  complete printed/PDF page 2, was text-read and visually inspected. It announces
  office operation from 10 March 2020 at 赤羽南1-10-4, after temporary operation
  at 神谷3-11-22. The current metropolitan directory confirms the new office
  address, but neither source establishes where the ground sensor was retained
  or transferred. The inventory's equipment dates precede the office return.
  The exact address therefore remains null, with municipality/ward precision
  unchanged. The November 2019 third-party relocation-tender lead is not an
  inspected official specification or completion record. Approved name
  **Akabaneminami** is unchanged.
- **Mimasaka Mirai `3321538`: obsolete public-GIS host qualified.** The normal
  public Okayama selected-layer search returned named feature `4897-26`,
  美作市役所, explicitly at **美作市栄町38-2**. Its complete attributes were
  read; this is the former host, not the successor Mirai installation. An
  all-attribute 美来 search returned zero; the feature-ID attribute endpoint
  returned no further record. No layer update date was established. This
  completes the previously pending named-feature lookup without adding a host.
- **Onojo Akebonomachi `4021930`: processor-only relocation qualified.** The
  [official contract 22774](https://www.city.onojo.fukuoka.jp/kiji0032194/index.html)
  specifies 計測震度計（処理部）移設 一式 and system testing at
  大野城市曙町二丁目2番1号, contracted 20 May 2021 for 21 May–21 July 2021.
  Its complete body establishes contracted processor work, not a ground-sensor
  host or completed sensor transfer. The selected current appendix section
  (48 pages) was fully native-text searched without another host; this is not
  a complete visual examination of low-text pages or other sections.
- **Yamanakako `1942531`: current-plan host gap qualified.** The
  [current plan publication](https://www.vill.yamanakako.lg.jp/info/41)
  supplies the March 2025 amended main plan (403 pages) and appendix (229 pages).
  Both were recovered and fully native-text searched. Main-plan PDF page 284 /
  printed page 276 was also rendered and visually inspected: its meter is an
  input to a communications/mobilization diagram, not a published installation
  site. Page 322 concerns generic Tokai observations. No named host was found;
  the office contact at 山中237-1 is not installation evidence. This is not a
  whole-document visual/OCR negative.

Already applied once, with protected fields/order/prior provenance preserved
and zero address/precision mismatches during research:
`update_senju_nakaicho_postmove_inventory_address.mjs`,
`update_akabane_minami_inventory_facility_only.mjs`,
`record_mimasaka_obsolete_public_gis_host.mjs`,
`record_onojo_processing_unit_relocation_gap.mjs`, and
`record_yamanakako_current_plan_host_gap.mjs`. Do not rerun them.

### Previous checkpoint's saved placement — Hommachi / Yoyogi fire branch

- `1311350`, approved English name **Hommachi**, now records
  `渋谷消防署代々木出張所` / descriptive English **Shibuya Fire Station, Yoyogi Branch**,
  at **東京都渋谷区本町1-6-6**. This is a facility/address addition, not a station rename.
- The public [University of Tokyo SK-net fire-service inventory](http://www.sknet.eri.u-tokyo.ac.jp/OBS/obs_shobo.html),
  heading 11 January 2022, explicitly names that host for `TFD 0139130`;
  the separate `TFD 013` row names the same branch. Its former identifier
  `0530640 before 21 February 2012` is not interpreted as a transfer date.
  Complete selected rows and column headings were read without registration
  or restricted waveform access.
- Two independent official Tokyo Fire Department / Shibuya guides,
  [建物の使用を開始する方へ](https://www.tfd.metro.tokyo.lg.jp/content/000044114.pdf)
  and [届出内容に関する注意事項](https://www.tfd.metro.tokyo.lg.jp/content/000041970.pdf),
  each one complete page, were text-read, rendered and visually inspected.
  Both publish the named branch at 本町1-6-6; the latter also gives 151-0071.
  This is not Shibuya City Hall in Udagawacho or the ward's administrative
  Hommachi branch office.
- The stored address is the inventory host's address, not a surveyed sensor
  enclosure/floor, a fresh 2026 instrument inspection or an operational-continuity
  recertification. No source-printed seven-digit JMA-code crosswalk or physical
  transfer date is asserted. These source-age and association limits are saved
  in the JSON note.
- `tools/station_names/update_shibuya_hommachi_yoyogi_fire_address.mjs` was
  dry-run and applied once during research. Do not rerun it. The research save
  checked all 4,360 records for protected fields, order, unrelated-row preservation,
  prior provenance and address/precision consistency, with zero mismatches;
  the saved selected record was reopened. This documentation update only checks
  the selected record/script and unchanged JSON hash, not a coverage recount.

### Previous checkpoint's saved Tokyo additions

The following 11 host/address records are saved in the authoritative JSON:

| Station code | Source-supported host facility | Published Japanese address |
| --- | --- | --- |
| `1310632` | Taito City Office main building grounds | 東京都台東区東上野4丁目5番6号 |
| `1310650` | Nihonzutsumi Fire Station | 東京都台東区千束四丁目一番一号 |
| `1311030` | Meguro City Disaster Prevention Center | 東京都目黒区中央町一丁目9番7号 |
| `1310230` | Chuo City Office | 東京都中央区築地一丁目1番1号 |
| `1310730` | Sumida City Office | 東京都墨田区吾妻橋一丁目23番20号 |
| `1310151` | Kojimachi Fire Station | 東京都千代田区麹町1-12 |
| `1310852` | Joto Fire Station | 東京都江東区亀戸6-42-9 |
| `1310951` | Ebara Fire Station | 東京都品川区平塚3-16-20 |
| `1310250` | Nihonbashi Fire Station | 東京都中央区日本橋兜町14-12 |
| `1310750` | Mukojima Fire Station | 東京都墨田区東向島6-22-3 |
| `1310950` | Shinagawa Fire Station | 東京都品川区北品川3-7-31 |

- Taito: the [adopted fiscal 2024 disaster plan](https://www.city.taito.lg.jp/bosai/houshin/bosaikaigi/chikibou_r6.files/r6chiikibou00.pdf),
  printed page 273 / PDF page 295, explicitly identifies both instrument hosts.
  The complete page was text-read and visually inspected during research. The
  [current hall guide](https://www.city.taito.lg.jp/kusei/shisetsu/kuyakusho/chosha.html)
  and [metropolitan fire-station ordinance](https://www.reiki.metro.tokyo.lg.jp/reiki/reiki_honbun/g101RG00002227.html)
  independently supply their addresses. These are host-site addresses, not
  surveyed sensor positions.
- Meguro, Chuo and Sumida: the public University of Tokyo Earthquake Research
  Institute [metropolitan observation inventory](http://www.sknet.eri.u-tokyo.ac.jp/OBS/obs_tocho.html),
  heading last updated **2 January 2021**, explicitly names the hosts for
  `TKY.1100`, `TKY.1020` and `TKY.1070`. Independent official municipal guides
  supply the addresses; the JSON retains each URL. Chuo's current hall remains
  in use while redevelopment is considered. Sumida's renovation notice does
  not establish any sensor move or floor. A Meguro office's basement address
  does not locate the sensor in that basement.
- Six fire stations: the public [fire-service observation inventory](http://www.sknet.eri.u-tokyo.ac.jp/OBS/obs_shobo.html),
  heading last updated **11 January 2022**, explicitly names their hosts;
  [Tokyo's official facility directory](https://www.metro.tokyo.lg.jp/tosei/iken-sodan/sodan/kesatsu)
  independently supplies the addresses. The selected Nihonbashi, Mukojima and
  Shinagawa rows apply from 1 March 2018; separate rows ending February 2018
  are not substituted. Kojimachi's pre-2012 identifier history is not a move date.
- The dated inventories are not fresh 2026 instrument inspections or full
  operational-continuity recertifications. Matching uses explicit installation
  hosts and independently published localities, not coordinates/proximity or a
  claimed source-printed seven-digit JMA-code crosswalk. Facility English is
  descriptive; approved station names remain unchanged. Only selected public
  host statements were used, without logging in or retrieving restricted
  waveform data; no whole-catalogue import was performed.

### Earlier saved 68-address documentation checkpoint

All eight placement scripts below were dry-run and applied once during research.
The previous documentation update independently reopened their 68 selected JSON records
and confirmed each saved address, facility, precision and unchanged approved
English/Japanese name against its script, without executing any update script.

| Applied script under `tools/station_names/` | Exact-address additions | Saved station codes |
| --- | --- | --- |
| `update_ten_tokyo_fire_inventory_addresses.mjs` | 10 | `1310353`, `1311153`, `1311253`, `1311452`, `1310550`, `1310352`, `1311252`, `1311150`, `1311250`, `1310451` |
| `update_thirteen_tokyo_fire_inventory_addresses.mjs` | 13 | `1321351`, `1320952`, `1311850`, `1312351`, `1322152`, `1311951`, `1311950`, `1321852`, `1312252`, `1311152`, `1311451`, `1310854`, `1320352` |
| `update_eight_tokyo_municipal_inventory_addresses.mjs` | 8 | `1310432`, `1311931`, `1312230`, `1320631`, `1320730`, `1321331`, `1322030`, `1336330` |
| `update_morishita_komiya_tsukishima_inventory_addresses.mjs` | 3 | `1310850`, `1320150`, `1310253` |
| `update_eight_saitama_city_inventory_addresses.mjs` | 8 | `1110230`, `1110430`, `1110530`, `1110630`, `1110730`, `1110831`, `1110930`, `1111031` |
| `update_thirteen_saitama_hall_inventory_addresses.mjs` | 13 | `1120930`, `1121230`, `1121530`, `1121730`, `1121931`, `1122530`, `1122730`, `1122930`, `1123031`, `1123530`, `1124130`, `1124230`, `1124331` |
| `update_kumagaya_three_warabi_inventory_addresses.mjs` | 4 | `1120230`, `1120231`, `1120232`, `1122331` |
| `update_nine_saitama_town_inventory_addresses.mjs` | 9 | `1132430`, `1132630`, `1132730`, `1134130`, `1134730`, `1136230`, `1136330`, `1146430`, `1146530` |

- Tokyo's 34 additions use the dated public metropolitan/fire-service inventories
  linked above, paired with independent official facility addresses. They include
  the Takanawa and other formerly pending fire stations; Haneda, Egota, Edagawa,
  Kichijoji, Morishita, Komiya and Tsukishima branches; and eight municipal hosts.
  `1320952` (Machida Honmachida) and `1322152` (Kiyose Nakakiyoto), previously
  lacking host proof, now have explicit fire-station placements. Older statements
  below describing those records as locality-only are superseded by these saves.
- Saitama's 34 additions use the public [Saitama installation inventory](http://www.sknet.eri.u-tokyo.ac.jp/OBS/obs_saitama.html),
  heading last updated **16 May 2026**, paired with independently published
  municipal/school addresses. The complete selected rows and column headings
  were read. The inventory's date is not a physical inspection date for every
  instrument, and no source-printed seven-digit JMA-code crosswalk is claimed.
  Important distinctions: `1110831` is at **Urawa Osato Elementary School**,
  `埼玉県さいたま市南区別所7丁目14-28`, not the nearby South Ward Office;
  `1111031` is at **Iwatsuki Hommaru Community Center**,
  `埼玉県さいたま市岩槻区本丸3-17-1`, not the relocated ward office;
  `1122331` is at **Warabi Civic Hall**, `埼玉県蕨市中央4-21-29`, not City Hall.
  Official guides distinguish those sites; their URLs remain in the JSON.
  Iruma/Niiza reconstruction context does not establish a sensor wing, floor,
  within-parcel position or transfer date.
- The nine latest town hosts are Miyoshi, Moroyama, Ogose, Namegawa, Yoshimi,
  Minano, Nagatoro, Sugito and Matsubushi town halls. Moroyama's AED facility
  table supplies only the office address; the earthquake-instrument host comes
  separately from the installation inventory. Minano's office-location ordinance
  is independently corroborated by the current municipal homepage. Sugito's
  address is not an assignment to a future replacement building.
- `record_arakawa_disaster_center_continuity_evidence.mjs` was applied once as
  provenance only. `1311830` remains without an assigned facility/address:
  the dated inventory names the former Disaster Prevention Center, and an
  official 2018 facility sheet publishes its address, but the February 2024
  policy says the department moved in FY2019 while unspecified equipment
  remained. That does not identify the meter or prove its retention/transfer.
  The 2025 election-page address is indexed corroboration only; direct retrieval
  returns HTTP 404. The saved note retains these qualifications, confirmed during
  this documentation update; no placement promotion or coverage change resulted.

### Saved since the previous documentation checkpoint: 16 Saitama addresses

These three placement scripts were dry-run and applied once during research.
This documentation update verified their selected saved JSON records without
executing an update script or recounting coverage. The May 2026 public inventory
names the installation hosts; independent official facility guides supply the
addresses. The inventory date remains provenance, not a fresh sensor inspection.

| Applied script under `tools/station_names/` | Exact-address additions | Saved station codes |
| --- | --- | --- |
| `update_eight_saitama_town_branch_inventory_addresses.mjs` | 8 | `1134631`, `1138130`, `1138333`, `1134930`, `1134931`, `1123930`, `1124532`, `1121734` |
| `update_seven_saitama_fire_branch_inventory_addresses.mjs` | 7 | `1121430`, `1121440`, `1120333`, `1120331`, `1120731`, `1120733`, `1120735` |
| `update_higashichichibu_existing_office_inventory_address.mjs` | 1 | `1136930` |

- The eight town/branch hosts are Kawajima, Misato and Kamikawa town halls;
  Tokigawa's second and main buildings; Sakado City Hall; Fujimino Oi General
  Branch; and Konosu Fukiage Branch. The direct [Tokigawa main-building guide](https://www.town.tokigawa.lg.jp/info/292)
  was recovered and independently confirms 大字玉川2490番地; this is no longer
  pending or based on another building's contact footer.
- The seven fire/branch hosts are Kasukabe Showa General Branch and Fire
  Headquarters; Kawaguchi East Fire Station Angyo Branch and Hatogaya Branch
  Office; and Chichibu Yoshida, Arakawa and Otaki general branches. Angyo's
  official address is 安行領家968. The sandbag-distribution table supplies only
  that address; the installation inventory supplies host proof, and the fire
  jurisdiction page corroborates only the parent organization. Hatogaya's
  三ツ和1-14-3 remains the branch site despite moves of other departments;
  neither its first-floor office nor the main-hall mailing address locates the sensor.
- Higashichichibu `1136930`: the saved existing Village Office address is
  **埼玉県秩父郡東秩父村大字御堂634番地**, independently published in the
  [official access guide](https://www.vill.higashichichibu.saitama.jp/soshiki/01/muraaccess.html).
  The [February 2026 newsletter](https://www.vill.higashichichibu.saitama.jp/uploaded/attachment/6007.pdf),
  complete printed/PDF page 13, was text-read and visually inspected during
  research. It plans new-building construction through June 2027, opening in
  September 2027 and subsequent demolition/external works through August 2028.
  These are not meter-transfer dates. The [construction-progress page](https://www.vill.higashichichibu.saitama.jp/site/sintyousyakensetu/sintyousya-kouji-shintyoku.html)
  describes steel-frame work, not a completed replacement office. No future
  building, sensor enclosure, floor or room is assigned; recheck continuity
  when the replacement office opens. The unrecovered mechanical drawing was not used.
- `record_yashio_planned_meter_transfer_evidence.mjs` initially recorded the
  planned transfer for `1123431`. The 14 November checkpoint above records the
  confirmed facility and address. The
  [10 December 2023 newsletter](https://www.city.yashio.lg.jp/shisei/koho_kocho/kohoyashio/r5/kohoyashio0512.files/yashio_12P1-P6.pdf),
  complete printed/PDF page 2, was text-read and visually inspected: it plans
  meter-transfer work and an observation interruption from 27 December 2023
  to 10 January 2024. The [new-hall completion guide](https://www.city.yashio.lg.jp/shisei/assetmanagement/tyousyataishinka/shinchosya-kouji/shinchoshakansei.html)
  confirms building completion and office opening, not completed meter transfer.
  The [current hall guide](https://www.city.yashio.lg.jp/kurashi/shisetsuguide/shisetsuannai/shiyakusyo/index.html)
  publishes 中央一丁目2番地1. The SK-net inventory and JMA records in the latest
  checkpoint supply the installation evidence.

### Latest saved address and Miyazaki provenance

- Konosu Kawasato `1121733`: saved **鴻巣市川里支所** / descriptive facility
  English **Konosu City Office, Kawasato Branch**, at **埼玉県鴻巣市広田3141-1**,
  using `update_kounosu_kawasato_inventory_host_address.mjs`. The public
  [Saitama inventory](http://www.sknet.eri.u-tokyo.ac.jp/OBS/obs_saitama.html),
  heading updated 16 May 2026, explicitly names the host for SIT.082; the
  [current city guide](https://www.city.kounosu.saitama.jp/page/1555.html)
  identifies the branch within かわさと館 and independently publishes its address.
  The complete [9 September 2014 committee record](https://www.city.kounosu.saitama.jp/uploaded/attachment/4053.pdf),
  PDF page 42 / printed page 40, was text-read, rendered and visually inspected:
  it describes a temporary office move during July–December 2013 construction,
  not an instrument transfer. The [official appendix](https://www.city.kounosu.saitama.jp/uploaded/attachment/11217.pdf),
  complete PDF page 36 / printed page 28, was likewise inspected: the 8 May 1998
  agreement gives the former village office at 大字広田3141番地1. Historical
  and current official office records therefore use the same host-site parcel.
  The saved address identifies that named host site, not a new-building wing,
  room, floor or sensor enclosure. No uninterrupted operation through construction,
  sensor-transfer date or fresh physical inspection is asserted.
- `record_three_miyazaki_historical_host_address_gaps.mjs` saves notes and
  source URLs only for `4540132`, `4520238` and `4520239`. Their facilities,
  addresses and municipality/ward precision remain unchanged. The original
  [March 2001 catalogue](https://dil-opac.bosai.go.jp/publication/edm/pdf/edm_tr12.pdf),
  complete PDF page 17 / printed page 12, Table 2-1, was visually inspected with
  both network headings; its cover date was also checked. The historical
  intensity-network rows below must not be confused with the separate K-NET rows.

  - Takanabe Uwae `4540132`, historical row 95004: Town Hall grounds at
    上江1207-1. The [current municipal rules](https://www.town.takanabe.lg.jp/section/reiki_int/reiki_honbun/q627RG00000030.html),
    Article 2(2), give 上江8437. The [6 April 2009 prefectural gazette](https://www.pref.miyazaki.lg.jp/documents/2404/000118848.pdf),
    complete PDF/printed page 4, Notice 316, was text-read and visually inspected:
    it records the Town Hall revenue-stamp sales address changing between those
    numbers on 28 January 2006. It does not establish cadastral renumbering,
    physical office relocation or meter transfer; differing printed addresses
    alone are not proof of a physically different parcel.
  - Yamanokuchi Hananoki `4520238`, historical row 95037: Town Hall grounds at
    花木2005. The [current branch organization page](https://www.city.miyakonojo.miyazaki.jp/soshiki/9.html)
    gives 花木1934番地1. The [older facility guide](https://www.city.miyakonojo.miyazaki.jp/map/14533.html)
    still gives 花木2005; neither office address certifies the meter's current site.
  - Yamada Yamada `4520239`, historical row 95039: Town Hall grounds at
    山田3881. The [current branch organization page](https://www.city.miyakonojo.miyazaki.jp/soshiki/8.html)
    gives 山田3881番地7. An [indexed official facility-record lead](https://www.city.miyakonojo.miyazaki.jp/uploaded/attachment/36835.pdf)
    describes office functions moving to Yamada General Center on 30 March 2020,
    but direct retrieval returned 404 and the original complete page was not
    recovered or visually inspected. This is a qualified lead, not meter-transfer
    proof; a shared parent parcel number does not prove the meter occupies the
    current office subparcel.

Both scripts were dry-run and applied once during research, with protected-field,
record-order, prior-provenance and address/precision checks passing. This requested
documentation update reopened only the four affected JSON records and read the
scripts; it did not execute them or recount coverage. Approved names and coordinates
remain unchanged. The three historical-host qualifications add no placements.

### Remaining Saitama and latest research handoff

- Konosu Kawasato is now saved above; its complete construction-history and
  historical-address pages have been inspected. Do not repeat it as an address gap.
- Shiraoka `1124630`: the previously inspected 31 July 2026 meter-restoration
  notice does not name the host. The 2025 hall fire and subsequent temporary
  office arrangements do not establish the sensor's current site.
- Saitama Omiya Daimoncho (`1110331`) still needs direct evidence of the meter's
  installation site. The inventory names Omiya Elementary School in Miyacho,
  and other records identify a proposed destination at the new ward hall.

### Preceding saved provenance — no placement promotions

- Oita Maizurumachi `4420134`: the [March 2023 city earthquake plan](https://www.city.oita.oita.jp/o009/kurashi/anshinanzen/documents/sinnsai.pdf)
  has an indexed Fire Bureau meter statement, but now returns 404; the complete
  old page was not recovered. This is a qualified historical lead only. The
  [current index](https://www.city.oita.oita.jp/o009/kurashi/anshinanzen/1272444132022.html)
  links the [March 2025 earthquake plan](https://www.city.oita.oita.jp/o009/kurashi/anshinanzen/documents/shinsaitaisakuhen.pdf).
  Its complete PDF page 122 was text-read and visually inspected: the corresponding
  warning-reception paragraph omits the old meter sentence. That omission does
  not prove removal or relocation. The [official organization table](https://www.city.oita.oita.jp/o212/kurashi/anshinanzen/1180577976689.html),
  current as of 1 July 2024, distinguishes the Fire Bureau at 荷揚町3番45号
  from Central Fire Station at 舞鶴町一丁目1番1号; the [station guide](https://www.city.oita.oita.jp/o029/shisejoho/annai/1000000000193.html)
  independently confirms the latter address. Neither office relocation nor
  locality matching proves which site retains this meter. Saved notes and URLs
  using `record_oita_maizuru_fire_bureau_continuity_gap.mjs`; facility/address
  fields remain blank pending explicit current host or instrument-transfer evidence.
- Tokai `0834132`: the village's [FY2011 consultation follow-up](https://www.vill.tokai.ibaraki.jp/material/files/group/7/103001_20120710_0001.pdf),
  complete PDF page 10, row 25, was text-read and visually inspected with headings.
  The December 2011 column plans relocation; the distinct May 2012 column says
  meter-relocation work was completed on **27 March 2012**, following consultation
  with Ibaraki Prefecture. Neither origin nor destination facility/address is named.
  白方 identifies the consultation district, not a proven instrument site; the
  document also supplies no station-code crosswalk or proof against later moves.
  Saved notes and the source using
  `record_tokai_completed_meter_move_without_destination.mjs`; facility/address
  fields remain blank. Seek a direct destination/current-host record, not the
  village hall's contact address or a nuclear-facility meter.

Both scripts were dry-run and applied once during research, with protected-field,
record-order, previous-provenance and address/precision checks passing. This
preceding documentation update checked the two saved JSON records and scripts without
running either script or recounting coverage.

Remaining search-only leads are **not saved placements and not counted**:

- Munakata's [2018 plan comparison](https://www.city.munakata.lg.jp/kiji003938/3_938_10_3sshinkyuutaisyouhyou30.pdf)
  appears to replace an older fire-service host designation with 神湊出張所.
  Check the JSON first and visually distinguish old/new columns; do not mix them
  or treat a historic comparison as current continuity proof.
- Miyama's three stations already have exact addresses in the JSON; the plan
  lead is not a new address gap. Chikugo Yamanoi `4021130` already records the
  [official non-disclosure answer](https://www.city.chikugo.lg.jp/shisei/_5644/_7347/_31889.html?media=pc)
  withholding the precise site to prevent interference. Do not guess that site.

Additional completed searches supplied **no new host/address**:

- Oita's March 2026 appendix `tiikibousaikeikakushiryouhenr08.pdf` was searched
  in full (578 pages); relevant hits were generic intensity explanations, not
  a named Maizurumachi meter host. Do not repeat it as an uninspected inventory.
- Gojo's April 2024 earthquake-plan and appendix volumes were searched in full
  (114 and 193 pages), with matching passages read. They do not identify the
  Okaguchi `2920734` host. The JMA code-change notice establishes Honmachi to
  Okaguchi reporting changes, not a host or physical move date; do not reuse the
  old Honmachi City Hall parcel for Okaguchi. Nagahama's Biwa branch transfer
  evidence concerns another, already-addressed station, not Yahatahigashicho.
- The complete Sakai 2005 and two 2011 survey indices were checked; useful
  surveyed hosts were already covered or have later relocation gaps. The
  324-page March 2011 JMA monthly report was searched for installation/host
  wording; its explicit Nakanojo Kosame and Fujikawaguchiko Nagahama hosts are
  already addressed, not evidence for remaining nearby stations.
- Tokai's 24-page March 2019 nuclear-plant presentation was searched and matching
  pages read; generic installation criteria and plant meters do not identify the
  village reporting meter's destination. The old Mito installation list remains
  unrecovered, not a completed negative source inspection.
- Further Kobe searches found no direct host inventory for the remaining city
  stations. Wakakusa Elementary's disaster-response role alone is not meter
  evidence; historic JMA Nagata/Kaguracho observations and harbor/research networks
  must not be transferred to current municipal reporting sites. The previously
  completed current-plan searches remain recorded below and need not be repeated.
- Gifu's third-party 2025 maintenance-specification listing exposed no host table;
  its attachment is registration-gated and was not accessed. This does not apply
  to the login-free official procurement information system; its published
  weekday hours and the pending official inventory are recorded below. Saga's
  older specification link returned 404. These are access/source-recovery limits,
  not inspected documents proving absence of hosts.

Completed checks since the last documentation checkpoint supplied no additional
placements: the public SK-net Gunma, Tochigi and Ibaraki pages have blank selected
installation-facility columns; Chiba mainly supplies locality labels, including
a conflicting municipality entry, not usable host proof. Ora's 340-page and
Tamamura's 353-page plan text searches found generic network material, not named
hosts. Tatebayashi's selected PDF returned 404; that is not a completed negative
text search. Nagano and Shizuoka inventories cover prefectures with no remaining
JSON address gaps and should not be reprocessed. Kyoto's dated academic
field-survey captions mostly cover already-addressed sites or qualified former
sites; do not repurpose an explicitly uncertain caption. Kitaibaraki's City Hall
meter statement concerns Isohara, not the remaining Nakagocho station `0821540`.
Hyogo's prefectural list supplies locality labels, not individual host facilities.

Other Tokyo handoff: continue explicit public inventory rows, independently
checking branch addresses and relocation continuity. Morishita, Edagawa,
Honhaneda, Egota, Kachidoki, Komiya and Hommachi are completed above; other
relocation cases still require direct evidence.
The 11 remaining Tokyo records are `1311130`, `1311231`, `1311332`,
`1311631`, `1311753`, `1311830`, `1312153`, `1312352`, `1320433`, `1320651`
and `1322941`. Do not substitute Toshima's inventory host in Higashiikebukuro
for Minamiikebukuro, or Mitaka City Hall in Nozaki for Shinkawa. Fuchu's former
Shiraitodai fire branch was renamed/relocated to Asahi in December 2016, but
meter-transfer proof remains missing. Funabori's inventory parent name is
outdated; current branch naming/address alone does not establish continuity.
Setagaya's new hall, Nakano's 2024 hall move, Shibuya's rebuilt hall and Akabane's
relocation lead need continuity evidence before assigning replacement-site
addresses. The current Koto plan PDFs inspected for text extraction are image-only;
zero extracted text is not a negative host search. Chuo's alternate 454-page
revision and appendix text searches were completed without direct host proof,
with encoding limitations retained; do not repeat them as uninspected leads.

### Earlier completed placement batches

| Station code | Verified host facility |
| --- | --- |
| `1140830` | Yorii Town Hall |
| `1136130` | Yokoze Town Hall |
| `1134230` | Ranzan Town Hall |
| `1124530` | Fujimino City Hall Main Office |
| `0821631` | Kasama City Hall Main Office |
| `0820731` | Yuki City Hall |
| `0821730` | Toride Fire Headquarters |
| `0822431` | Moriya City Hall |
| `0821632` | Kasama City Hall Iwama Regional Branch |
| `0821634` | Kasama City Hall Kasama Regional Branch |
| `0830931` | Oarai Elementary School |
| `0821033` | Shimotsuma City Hall |
| `0921130` | Yaita City Hall |
| `0940730` | Nasu Town Hall Main Office |
| `0921430` | Sakura City Hall Main Office |
| `1052431` | Oizumi Town Hall (new building) |
| `0920639` | Nikko City Hall Main Office |
| `0920638` | Kuriyama Administrative Center |
| `0921633` | Minamikawachi Library |
| `0921635` | Ishibashi Library |
| `0941132` | Nakagawa Town Hall Main Office |
| `2152130` | Mitake Town Hall grounds |
| `2421435` | Inabe City Fire Brigade, Inabe First Division Station |
| `2421436` | Inabe City Fire Brigade, Daian North Division Station |
| `2421438` | Inabe City Hall Main Office |
| `2121532` | Yamagata Cable Television Station grounds |
| `4420834` | Taketa City Hall |
| `4420231` | Beppu City Hall grounds |
| `4420433` | Hita City Kamitsue Regional Office |
| `4420435` | Hita City Hall Main Office |
| `4420438` | Hita City Nakatsue Regional Office |
| `4420439` | Hita City Oyama Regional Office |
| `4420440` | Hita City Maetsue Regional Office |
| `4421134` | Usa City Hall Main Office |
| `4421135` | Usa City Ajimu Branch Office |
| `4121034` | Kanzaki City Chiyoda Branch Office (Chiyoda Community Exchange Center) |
| `2121835` | Motosu City Hall Main Office |

The subsequent 43 completed promotions are:

- Yokohama: 13 public-works offices, 16 fire-service hosts, six schools,
  Northern No. 2 Water Reclamation Center, and Yokohama Bayside Marina: 37 new
  exact addresses. The city's 10 July 2026 instrument-host inventory explicitly
  names the hosts; municipal, school, and marina-operator sources supply their
  published addresses. All 39 listed municipal hosts now have addresses,
  including two already-addressed records left unchanged. Matching combines
  the explicit ward host inventory with the published host locality; the sources
  are not claimed to contain seven-digit JMA station codes. The separate
  prefectural station `1410442` (Nihon Odori) remains unpromoted.
- Nerima: `1312051`, Shakujii Fire Station Oizumi Branch,
  `東京都練馬区東大泉6-34-44`; and `1312052`, Hikarigaoka Fire Station,
  `東京都練馬区光が丘2-9-1`. The ward's official FAQ, updated 4 February 2026,
  explicitly identifies the hosts and addresses. Its external FAQ service is
  linked from the ward's own homepage; private Tokyo Gas sensors are not used.
- Tama: `1322851`, Akigawa Fire Station,
  `東京都あきる野市伊奈466番地`; and `1320550`, Ome Fire Station Hinatawada
  Branch, `東京都青梅市日向和田2-309-1`. The responsible metropolitan official's
  4 October 2011 committee answer explicitly identifies these meter hosts;
  current fire-service guides supply their addresses. The historical placement
  statement is not represented as a fresh 2026 instrument inspection.
- Adachi: `1312152`, Adachi Fire Station Shinmei Branch,
  `東京都足立区神明南一丁目13番9号`; and `1312154`, Nishiarai Fire Station,
  `東京都足立区伊興二丁目5番11号`. The ward's 25 August 2005 newsletter
  explicitly identifies both hosts; current fire-service guides publish their
  addresses. The complete relevant newsletter page was read and visually
  inspected. Historical placement is distinguished from a current within-site
  survey. The separate Senju station was not assigned from this source because
  its host moved afterward and instrument-relocation evidence is still needed.

The preceding six completed promotions are:

| Station code | Verified host facility | Published Japanese address |
| --- | --- | --- |
| `1123132` | Okegawa City Hall | `埼玉県桶川市泉1丁目3番28号` |
| `1123331` | Kitamoto City Hall | `埼玉県北本市本町1丁目111番地` |
| `2822632` | Awaji City Ichinomiya Office | `兵庫県淡路市郡家170番地1` |
| `2822734` | Shiso City Ichinomiya Community Collaboration Center (Ichinopia) | `兵庫県宍粟市一宮町安積1347番地3` |
| `2822735` | Shiso City Chikusa Community Collaboration Center | `兵庫県宍粟市千種町千草168番地` |
| `2620931` | Nagaokakyo City Hall | `京都府長岡京市開田1丁目1番1号` |

- Okegawa's final March 2023 earthquake-response plan, printed page 260 / PDF
  page 8 of `shinnsaitaisaku.pdf`, explicitly places the meter at City Hall.
  The final-plan cover and complete relevant page were checked, including
  visual inspection; the July 2025 City Hall guide supplies the address. This
  completes the former November 2022 draft-plan lead.
- Kitamoto's adopted March 2024 response plan, printed page 3-2 / PDF page 4,
  explicitly places the meter at City Hall; printed page 3-42 independently
  confirms it. The cover and complete relevant pages were checked, including
  visual inspection of the first statement. The October 2025 official City Hall
  guide supplies the address; the undated draft was not used as final evidence.
- Awaji Gunge is directly identified behind Ichinomiya Office by Kobe and
  Hiroshima University field surveys from April 2013, independently corroborated
  by JMA's field report. The current municipal office guide supplies its address.
  These are historical host observations, not a fresh 2026 inspection; the rear
  parking description is source context, not a verified current meter position.
- Shiso's adopted July 2026 prevention plan, printed page 災害予防計画-8 / PDF
  page 14, directly lists both centers and their addresses. The inventory itself
  is dated 31 March 2024, not a new 2026 inspection. Current municipal guides
  support the center identities, superseding older 市民局 labels. The complete
  installation page was text-read and visually inspected.
- Nagaokakyo's current earthquake-response plan, printed page 100 / PDF page
  108 of `shinsaitaisaku2.pdf`, explicitly places the meter on City Hall grounds.
  The complete page was text-read and visually inspected; the official City Hall
  profile supplies the address. The plan index was updated 14 September 2026;
  that is not asserted as a plan-adoption or instrument-transfer date. During
  phased reconstruction, no particular hall wing, floor, or within-site position
  is claimed, and a budgeted relocation is not treated as a completed move.

The complete source URLs and qualifications for these six additions are retained
in their JSON records and guarded update scripts.

The preceding Hyogo/Chofu six completed promotions are:

| Station code | Verified host facility | Published Japanese address |
| --- | --- | --- |
| `2821832` | Ono City Disaster Prevention Center | `兵庫県小野市王子町809番地` |
| `2820230` | Amagasaki City Disaster Prevention Center | `兵庫県尼崎市昭和通2丁目6番75号` |
| `2822030` | Kasai City Hall | `兵庫県加西市北条町横尾1000番地` |
| `2848131` | Kamigori Town Hall | `兵庫県赤穂郡上郡町大持278番地` |
| `1320830` | Chofu City Hall | `東京都調布市小島町2-35-1` |
| `1320850` | Chofu Fire Station Tsutsujigaoka Branch | `東京都調布市西つつじヶ丘三丁目8番地3` |

- Ono's September 2022 municipal newsletter, printed page 4 / PDF page 3,
  directly identifies the center's meter and its transmission through the
  prefecture to JMA. The complete spread was text-read and visually inspected;
  the municipal center profile supplies its address. The separate main City
  Hall address in the page footer was not used.
- Amagasaki's 5 January 2024 policy-promotion meeting report, PDF page 3,
  records the fire bureau director's statement that JMA's published city
  intensity comes from the Disaster Prevention Center meter, describing its
  actual Noto earthquake observation. The cover and full relevant page were
  checked, including visual inspection; the February 2025 facility guide
  supplies the address. The department's fourth-floor contact is not the
  asserted meter location.
- Kasai's fiscal 2025 disaster-plan revision, printed page 27 / PDF page 33,
  explicitly lists the City Hall intensity meter and prefectural telemetry
  connection, separately from JMA and university instruments. The cover and
  complete table page were checked, including visual inspection; the municipal
  facility guide supplies the address. The plan index's 27 March 2026 update is
  not an installation or transfer date.
- JMA Kobe's August 2020 earthquake report, printed page 4 / PDF page 5,
  explicitly pairs station `2848131` (`上郡町大持`) with Town Hall.
  The complete page was text-read and visually inspected; the town's facility
  guide supplies the address. This is direct historical host evidence, not a
  placement inferred from the adjacent map.
- Chofu's 14 November 2015 council report, printed/PDF page 8, records the
  administration's answer placing the Kojimacho and Tsutsujigaoka reporting
  meters at City Hall and the fire-service branch. The cover and complete
  relevant page were recovered as cached full PDF text, resolving the earlier
  search-preview-only lead. Direct PDF retrieval returned 404 and screenshot
  retrieval failed: no visual verification or fresh download is claimed.
  City Hall's indexed official access-page text supplies its address (direct
  retrieval returned 403); the current Tokyo Fire Department guide supplies
  the branch address. Neither the main Chofu Fire Station nor the municipal
  Jindai branch office was substituted for Tsutsujigaoka Branch.

The six records retain all source URLs and retrieval qualifications in the JSON
and three guarded update scripts. Dated host statements are not represented as
fresh 2026 instrument inspections; no current room, floor, or precise within-site
position is asserted. Approved station names remain unchanged.

The preceding six completed promotions are:

| Station code | Verified host facility | Published Japanese address |
| --- | --- | --- |
| `1311730` | Kita City Disaster Prevention Center (Earthquake Science Museum) | `東京都北区西ケ原2-1-6` |
| `0521430` | Nikaho City Hall Nikaho Office | `秋田県にかほ市平沢字鳥ノ子渕21番地` |
| `0521431` | Nikaho City Hall Konoura Office | `秋田県にかほ市金浦字花潟93-1` |
| `0521432` | Nikaho City Hall Kisakata Office | `秋田県にかほ市象潟町字浜ノ田1番地` |
| `0721233` | Minamisoma City Kashima Ward Office | `福島県南相馬市鹿島区西町一丁目1番地` |
| `0734230` | Kagamiishi Town Hall | `福島県岩瀬郡鏡石町不時沼345` |

- Kita's fiscal 2024 individual-project list, printed/PDF page 2, row 46,
  explicitly places the intensity-meter renewal project at Disaster Prevention
  Center. The full page was text-read and visually inspected. The disaster-plan
  appendix, PDF page 28 / printed 資-26, independently distinguishes the
  center's meter from the Ward Hall intensity display. The official facility
  guide, updated 25 August 2026, supplies the address. The project period and
  budget do not prove a completed renewal date; the topology diagram does not
  prove a precise outdoor position. This completes the former prepared lead;
  the separate Kita Akabane Minami station remains unfilled.
- Nikaho's mayoral report of 22 February 2024, printed/PDF page 2, explicitly
  states that the meters at all three city halls recorded Shindo 3 during the
  1 January 2024 Noto earthquake. The complete page was text-read and visually
  inspected. The municipal hall/department guide, updated 10 April 2026, and
  hall-establishment ordinance identify the three hosts and their addresses.
  Composite matching pairs Hirasawa with Nikaho Office, Konoura with Konoura
  Office, and Kisakatamachi Hamanota with Kisakata Office; no source is claimed
  to publish all three seven-digit station codes in a single host table. The
  following paragraph's three evacuation shelters are not the meter hosts.
- The primary field-survey article in Bulletin of JAEE No. 47 (October 2022),
  printed page 7 / PDF page 9, section 3.1(4), explicitly places the Kashima
  Nishimachi meter at Kashima Ward Office. The complete page and the separate
  office/instrument photographs on printed page 8 / PDF page 10 were read and
  visually inspected. This concerns the March 2022 earthquake survey, not a
  fresh 2026 inspection. The official office guide, updated 29 March 2024,
  supplies the address; its second-floor department contact and separate main
  City Hall footer are not meter locations.
- Yuki Sakai's original 2011 survey page explicitly places the Kagamiishi
  Fujinuma meter behind Town Hall; the parent index dates the visit to
  7 April 2011. The complete Japanese HTML text was read using its original
  encoding; no new visual inspection of its photographs is claimed. The
  September 2025 council record, printed page 98 / PDF page 102, records the
  responsible official's answer that the 1972 hall remains in use with
  retrofitting/life-extension work, with replacement only a future consideration.
  The full answer page was text-read and visually inspected. This supports
  building continuity, not a fresh meter inspection. The current official
  map/access page supplies the address.

The full source URLs and qualifications remain in the six JSON records and
four guarded update scripts. English facility labels are descriptive, not
asserted as official English titles. Approved station names are unchanged;
no current room, floor, precise within-site position, or transfer date is claimed.

The preceding five completed promotions are:

| Station code | Verified host facility | Published Japanese address |
| --- | --- | --- |
| `0730131` | Koori Town Hall | `福島県伊達郡桑折町大字谷地字道下22番地7` |
| `0754633` | Futaba Town Hall | `福島県双葉郡双葉町大字長塚字町西73番地4` |
| `1322431` | Tama City Hall | `東京都多摩市関戸六丁目12番地1` |
| `1322450` | Tama Fire Station Tama Center Branch | `東京都多摩市鶴牧一丁目27番1号` |
| `1322530` | Inagi Fire Station | `東京都稲城市東長沼2111番地` |

- Koori: Kazuo Seo's primary field report hosted by the Architectural Institute
  of Japan, PDF page 12, explicitly captions the Town Hall meter in its appendix
  about the February 2021 earthquake and distinguishes the newly relocated hall
  from the former annex. The cover/context and complete appendix page were read,
  and the host page was visually inspected. The official hall guide, updated
  5 January 2026, supplies the address. This is historical host evidence, not a
  fresh 2026 meter inspection or an exact instrument-transfer date.
- Futaba: prefectural contract `21-05010-0006`, signed 10 February 2022,
  explicitly describes relocating the equipment from Morotake Community Hall to
  the temporary Town Hall in Nagatsuka Machinishi. Both image-only contract pages
  were visually inspected in full. JMA's 24 October 2022 notice, PDF page 3,
  identifies the relocation from `0754632` to `0754633`; its full table was read
  and visually inspected. The March 2025 municipal facility plan, printed/PDF
  page 6, identifies the 2022 hall and address, independently published on the
  current town homepage. Neither the contract's scheduled completion nor the
  XML parameter effective date is asserted as the actual physical move date.
  The former Morotake and off-site Iwaki office addresses are not used.
- Tama: the adopted August 2025 disaster plan, printed page 177 / PDF page 192,
  section 6, explicitly places operational network meters on City Hall grounds
  and at Tama Fire Station Tama Center Branch. The cover and complete relevant
  page were read, and the host page was visually inspected; the draft was not
  used. The current municipal hall guide and Tokyo Fire Department branch guide
  supply the two addresses. The 25 September 2026 hall-reconstruction update is
  basic-design work, not evidence of a completed instrument move. The municipal
  fire-facility list independently supports the branch address in indexed
  official text; direct retrieval omitted its dynamic rows. The separate main
  fire station in Suwa and municipal station-counter office in Ochiai are not
  these hosts. The plan's second-floor disaster-control room is not the meter.
- Inagi: the fiscal 2024 administrative report, printed page 195 / PDF page 196,
  section 5, directly identifies the maintained seismometer system as installed
  at the fire station. The cover and complete relevant page were read and the
  table visually inspected. The official facility guide, updated 16 May 2025,
  names Inagi Fire Station and supplies the address. Matching uses the explicit
  host statement, Higashinaganuma locality and sole bundled Inagi reporting
  station; no source is claimed to publish its seven-digit code. This is the
  municipal fire station, not a Tokyo Fire Department branch or City Hall.

These five records retain all source URLs and full qualifications in the JSON
and three guarded update scripts. The composite host/locality matches are not
represented as a single published code-to-address inventory. English facility
labels are descriptive; approved station names remain unchanged. No fresh 2026
meter inspection, current room/floor or precise within-site position is asserted.

The latest four completed promotions are:

| Station code | Verified host facility | Published Japanese address |
| --- | --- | --- |
| `1120831` | Tokorozawa City Hall | `埼玉県所沢市並木一丁目1番地の1` |
| `1124030` | Satte City Hall grounds | `埼玉県幸手市東4丁目6番8号` |
| `1144231` | Miyashiro Town Hall grounds | `埼玉県南埼玉郡宮代町笠原1丁目4番1号` |
| `1130130` | Ina Town Hall | `埼玉県北足立郡伊奈町中央四丁目355番地` |

- Tokorozawa: the [15 March 2022 Budget Standing Committee record](https://www.city.tokorozawa.saitama.jp/shigikai/tokubetuiinkaijyouhou/jyonininkai/yosankaigikiroku.files/r4.3.15yosan.pdf),
  printed page 31 / PDF page 30, records two responsible officials explicitly
  identifying the reporting instruments at Meiho Elementary School and City
  Hall. Opening/context and the full relevant page were read; the host page was
  visually inspected. The official hall guide supplies the Namiki address; the
  school guide independently places the other host in Kitayurakucho. The
  already-addressed `1120820` record was left unchanged. This composite match
  is not a published seven-digit-code inventory or a fresh 2026 inspection.
- Satte and Miyashiro: JMA Kumagaya's [18 March 2011 field-survey release](https://www.data.jma.go.jp/kumagaya/shosai/topics/2011/20110318.pdf),
  complete cover/summary page 1, explicitly names both reporting points and
  places their instruments on the respective hall grounds. The page was
  text-read and visually inspected. The report distinguishes surrounding
  ground subsidence from the inspected meter bases, which had no tilt or
  cracks. Satte's hall-management rules and current hall guide supply its
  address; Miyashiro's official residential-address guide, updated 17 September
  2026, and administrative profile, updated 9 June 2026, supply its address.
  The historical survey is not represented as a fresh 2026 inspection.
- Ina: the adopted April 2023 [earthquake-response plan](https://www.town.saitama-ina.lg.jp/cmsfiles/contents/0000007/7508/shinsai.pdf),
  printed page 2-139 / PDF page 139, section 2.3(1), explicitly identifies the
  meter installed at Town Hall. The parent index and cover establish the
  revision; the full host page was text-read and visually inspected. The
  official access guide supplies the Chuo address. The [fiscal 2026 implementation plan](https://www.town.saitama-ina.lg.jp/cmsfiles/contents/0000000/30/r8_zissikeikaku.pdf),
  issued February 2026, printed page 31 / PDF page 33, schedules the meter move
  for fiscal 2027 (Reiwa 9), not as completed in 2026. Its cover and full table
  page were read and the table visually inspected. The 9 June 2026 construction
  notice reports works starting in January and changed visitor parking, not a
  completed meter transfer. The record therefore identifies the documented
  existing hall site, not a replacement wing or a guessed instrument position.

These four records retain all source URLs and detailed qualifications in the
JSON and three guarded scripts. English facility labels are descriptive;
approved station names remain unchanged. No current room, floor, exact
within-site position, installation date or physical transfer date is asserted.

The latest seven saved records, added after those four, are:

| Station code | Source-supported facility | Published address retained in JSON |
| --- | --- | --- |
| `1034530` | Yoshioka Town Hall | 群馬県北群馬郡吉岡町大字下野田560番地 |
| `4544232` | Hinokage Town Hall | 宮崎県西臼杵郡日之影町大字七折9079番地 |
| `2634431` | Ujitawara Town Hall | 京都府綴喜郡宇治田原町大字立川小字坂口18番地の1 |
| `2610142` | Kyoto City Kita Fire Station | 京都府京都市北区大宮西脇台町17番地の2 |
| `2822832` | Takino General Park Gymnasium (Skypia) | 兵庫県加東市河高4007番地 |
| `2822833` | Kato Fire Station Tojo Branch | 兵庫県加東市天神123番地 (confirmed 14 November 2026) |
| `2821633` | Takasago City Hall | 兵庫県高砂市荒井町千鳥1丁目1番1号 |

Their evidence and qualifications are retained in the JSON:

- Yoshioka: the adopted February 2026 plan's [appendix volume 1](https://www.town.yoshioka.lg.jp/chousei/pdf/4b62ad06edd8b5f72cc827b16b55108c.pdf),
  printed pages 221–222 / PDF pages 17–18, reproduces the prefecture/town
  intensity-network installation agreement. Both complete scanned pages were
  visually inspected. Articles 2, 3 and 7 establish the town-government-building
  host, use of its facilities/grounds, and the intensity meter. The agreement
  dates from 1 January 1997 with automatic renewal; inclusion in the adopted
  2026 plan is not a fresh sensor inspection. The referenced separate equipment
  schedule is not reproduced. The official access page and an independent
  municipal article updated 19 August 2026 support Shimonoda 560; no specific
  wing or within-site position is claimed.
- Hinokage: the [28 February 2022 prefectural assembly minutes](https://www.pref.miyazaki.lg.jp/documents/82306/202202_1.pdf),
  printed page 165 / PDF page 177, record the responsible official confirming
  completed hall-associated meter relocation and resumed normal operation after
  JMA approval. The cover, complete relevant page and following discussion were
  read; the relevant page was visually inspected. The [official new-hall guide](https://www.town.hinokage.lg.jp/docs/2016031600018/),
  published 6 May 2021, supplies Nanaori 9079. Neither publication date is treated
  as the exact physical instrument-transfer date, and the old hall is not used.
- Ujitawara: the [20 October 2015 committee minutes](https://www.town.ujitawara.kyoto.jp/material/files/group/15/20151020sousan.pdf),
  page 71 with preceding speaker context, explicitly identify the former Araki
  hall-ground meter. The intensity-six-lower passage is a drill scenario, not
  an actual earthquake observation. The [fiscal 2020 executed-results report](https://www.town.ujitawara.kyoto.jp/material/files/group/3/R2_syuyonasesaku.pdf),
  printed page 5 / PDF page 7, explicitly records completed seismic-network
  equipment relocation with the new hall. The full relevant pages were read
  and visually inspected. The [current hall guide](https://www.town.ujitawara.kyoto.jp/soshiki/yakuba/yakubashokai/518.html)
  supplies Tachikawa Sakaguchi 18-1. This composite evidence supports the new
  host without assigning the former Araki address or inferring an exact move date.
- Kyoto Kita: the current official plan's [observation-site inventory](https://bousai-city-kyoto.meclib.jp/library/books/bk-siryou02/book/pdf/0038.pdf),
  printed page 72 / e-book page 38, explicitly dated 1 July 2025, identifies the
  city-managed Kita site as Kita Fire Station at Omiya Nishiwakidaicho 17-2.
  The entire single-page PDF was text-read and visually inspected. The official
  fire-service directory dated 21 April 2025 independently confirms the address.
  The 26 March 2021 fire-station move notice distinguishes the former Shichiku
  Shimomidoricho 87 site; its building-opening time is not a sensor-transfer date.
- Kato: the [municipal instrument-host article](https://www.city.kato.lg.jp/kakukanogoannai/soumuzaiseibu/bosaika/bosai001/14915.html),
  updated 29 March 2024, explicitly names the gymnasium and Tojo fire branch
  among the city's three meter hosts. The complete body was read. The official
  sports guide and municipal facility directory independently agree on Kotaka
  4007 for the gymnasium, distinguishing other Takino sports/office facilities.
  For Tojo Branch, the [fire-authority facility guide](https://kitaharima119.net/home/sisetu/sisetu.html)
  and its [15 June 2023 work-site notice](https://kitaharima119.net/home/gyousei/nyuusatu/230615-1.html)
  publish Tenjin 123, while the still-published municipal directory dated
  28 December 2021 gives Tenjin 129 for the same branch and phone number.
  The 14 November checkpoint records Tenjin 123 after checking the newer city
  disaster-plan appendix and fire-authority building records. The 2023 work
  concerns radio-base relocation supervision.
- Takasago: the city's [6 January 2026 disaster-network message](https://bosai.net/announce/detail?info=149634)
  explicitly reports the City Hall meter's intensity-two observation that
  morning. The full original municipal message was retrieved and read; the city
  independently confirms this disaster-information service. The official hall
  guide, updated 24 September 2026, supplies Arai-cho Chidori 1-1-1 and
  distinguishes the south annex at 2-2-16. The site address is recorded without
  claiming a particular building wing, room or sensor position. The September
  2021 main-hall completion date is not treated as an instrument-move date.

All seven retain their approved station names and prior source URLs. English
facility labels are descriptive, not asserted official English titles. Composite
host/address matching is not represented as a source publishing the seven-digit
station code, nor as a fresh 2026 physical sensor inspection.

Since that seven-record batch, one exact address and one provenance-only
conflict note have been saved:

- Nogi `0936430` (`野木町丸林`): **Nogi Town Hall / 野木町役場**, at
  `栃木県下都賀郡野木町大字丸林571番地`. The adopted March 2023
  [disaster plan](https://www.town.nogi.lg.jp/data/doc/1679615868_doc_33_0.pdf),
  printed page 震災－応急－205 / PDF page 220, explicitly places the single
  intensity meter between the main hall and annex. The cover and complete
  relevant page were text-read and the relevant page visually inspected.
  The [official plan index](https://www.town.nogi.lg.jp/anzen_anshin/bousai/page000639.html)
  identifies the adopted publication; the [hall guide](https://www.town.nogi.lg.jp/cyousei/cyousya_annai/page001313.html),
  updated 1 April 2026, and independent [access guide](https://www.town.nogi.lg.jp/cyousei/profile/page001655.html)
  corroborate Marubayashi 571. Matching uses the explicit host and sole bundled
  Nogi reporting station, not coordinates. The between-buildings description
  is dated 2023 evidence, not a fresh 2026 sensor inspection. The English
  facility label is descriptive; the approved station name is unchanged.
- Shinonsen `2858631` (`新温泉町湯`): **no promotion**. The adopted February
  2025 [earthquake plan](https://www.town.shinonsen.hyogo.jp/uppdf/1740557053.pdf),
  printed page 39 / PDF page 50, lists the Onsen General Branch Office meter
  at Yu 1604. However, the [December 2006 newsletter](https://www.town.shinonsen.hyogo.jp/shinonsen/kouhou/061214.pdf),
  full page 5, announces branch relocation to Yu 990-8, with ordinary service
  starting 4 January 2007. Both relevant PDF pages were read and visually
  inspected. The [current office guide](https://www.town.shinonsen.hyogo.jp/page/?mode=detail&page_id=2bfcaf22a8b15dbc485514b0e46671c9)
  places the branch/community center at 990-8, while the [department page](https://www.town.shinonsen.hyogo.jp/section_detail.php?id=3b1c1ffc224d684c69d6bbadf6b2bf9c)
  distinguishes Yakushiyu at 1604. The plan may describe a retained former
  meter site or stale office information; inspected sources do not settle
  instrument continuity. Only the note and source URLs changed. Facility and
  address fields remain blank, and this station remains among the 762 needing
  facility/address research. Seek a current installation inventory or explicit
  meter-relocation evidence, not another ordinary office address.

Two further exact-address records have since been saved and individually guarded:

- Chichibu `1120734` (`秩父市熊木町`): **Chichibu City Hall / 秩父市役所**,
  `埼玉県秩父市熊木町8番15号`. The adopted fiscal 2023 revision, emergency-response
  volume, printed page 3-37 / PDF page 39, explicitly identifies the City Hall
  intensity meter. The 218-page volume was text-searched; the cover and complete
  relevant page were read and visually inspected. The [official plan index](https://www.city.chichibu.lg.jp/4102.html)
  identifies the adopted revision despite working-document wording in PDF
  metadata; the [official directory](https://www.city.chichibu.lg.jp/6214.html)
  independently supplies the named facility and address. Full PDF source URLs
  are retained in the JSON and guarded script. Matching uses the explicit host
  and unique 熊木町 reporting locality, not coordinates; Yoshida, Arakawa and
  Otaki were not assigned from this main-hall statement.
- Ota `1020530` (`太田市浜町`): **Ota City Hall / 太田市役所**,
  `群馬県太田市浜町2番35号`. The adopted April 2026 [disaster plan](https://www.city.ota.gunma.jp/uploaded/attachment/39566.pdf),
  printed page 応【震災】－1－2 / PDF page 279, explicitly lists 市役所震度計
  and 危機管理室内計測震度計. The 448-page plan was text-searched; the cover
  and complete relevant page were read and visually inspected. The [plan index](https://www.city.ota.gunma.jp/page/1690.html)
  confirms the adopted revision; the [hall access guide](https://www.city.ota.gunma.jp/page/1014037.html)
  and independent [prefectural facility table](https://www.pref.gunma.jp/page/14636.html)
  corroborate the address. The table may describe collection/display apparatus,
  so no ground-sensor room, floor or within-site position is asserted. The other
  Ota reporting localities were not assigned from this statement.

Both additions preserve the approved English/Japanese station names. Their English
facility labels are descriptive; neither source is claimed to print the seven-digit
code or establish a fresh physical inspection, sensor-transfer date or exact
within-site position.

Two more exact-address records were saved after Chichibu and Ota:

- Oshino `1942432` (`忍野村忍草`): **Oshino Village Hall / 忍野村役場**,
  `山梨県南都留郡忍野村忍草1514`. The [official plan index](https://www.vill.oshino.lg.jp/page/1772.html),
  updated 16 June 2025, links the adopted revision's earthquake volume.
  Its [complete host page](https://www.vill.oshino.lg.jp/uploaded/attachment/2179.pdf),
  printed page 207 / PDF page 33, section 4, explicitly identifies the meter at
  the village office building. The separately linked [cover](https://www.vill.oshino.lg.jp/uploaded/attachment/2547.pdf)
  is dated May 2025; the earthquake volume's older attachment number is not an
  independently verified May 2025 cover date. The [hall guide](https://www.vill.oshino.lg.jp/page/1669.html)
  supplies the full address. Matching uses the explicit host and sole bundled
  Oshino reporting station, not coordinates. The approved Shibokusa name stays.
- Ogori `4021630` (`小郡市小郡`): **Ogori City Hall / 小郡市役所**,
  `福岡県小郡市小郡255番地1`. The adopted June 2026 [initial-response manual](https://www.city.ogori.fukuoka.jp/download_file/view/44442/735),
  complete PDF page 22, explicitly lists the meter installed in 防災安全課.
  The preceding response page and [municipal organization table](https://www.city.ogori.fukuoka.jp/1139/1145/4453)
  identify the division at City Hall; the [hall guide](https://www.city.ogori.fukuoka.jp/1139/1145/2009)
  and division guide supply the address. The [plan index](https://www.city.ogori.fukuoka.jp/197/702/735)
  confirms the current June 2026 edition, replacing the May 2025 discovery lead.
  The office reference may concern collection/display apparatus: it does not
  locate the outdoor ground sensor on a particular floor or in a room. Matching
  uses the explicit instrument reference and sole bundled Ogori reporting
  station, not coordinates; the approved Ogori name stays.

Both complete relevant PDF texts were read from public cached views, not merely
search previews. Direct retrieval returned 404 for Oshino and 403 for Ogori;
screenshots failed with cache miss. No visual or fresh physical sensor inspection
is claimed. Neither composite source chain is represented as a published
seven-digit-code inventory, exact within-site position or physical transfer date.
The JSON retains full qualifications and source URLs; English facility labels
are descriptive, and approved English/Japanese station names remain unchanged.

Doshi `1942232` (`道志村釜之前`) received **provenance only**, not a placement:
the [17 February 2021 JMA notice](https://xml.kishou.go.jp/20210217_jmaxml_info_1.pdf),
cover and full PDF page 3, explicitly lists `1942231 道志村役場` to
`1942232 道志村釜之前` under relocated observation points. Both pages were read
and visually inspected. The parameter change takes effect at noon on 17 March
2021; that is not a proven physical move time. No destination host/address is
published there. The older 2012 Village Hall preview predates the relocation
and cannot establish today's host. Only note/source URLs changed; coverage did
not change, and the current host/address remain blank.

The earlier exact-address additions retain the published Japanese address and direct primary
station/instrument-to-facility evidence in the JSON. Yokoze's installation
inventory is explicitly identified as a published January 2026 draft. Ranzan's
official newsletter identifies the instrument at the town hall; Fujimino's
historical position description is not presented as a verified current
within-site position. Kasama's national field-survey report distinguishes the
main hall from its branches. Yuki's relocation evidence identifies the new
Chuocho station and avoids the former hall's address in the newsletter header.

The subsequent ten records retain the following evidence and qualifications:

- Toride's fire-service annual report identifies the instrument in the
  headquarters building and publishes its Ino address; the national fire-service
  directory independently corroborates that address. Its first-floor description
  is historical, not a fresh inspection of the instrument's current position.
- Moriya's council transcript contains the responsible official's explicit
  answer placing the instrument at City Hall, not merely a councillor's question.
- Kasama's council answer confirms the Iwama installation; contemporary and
  current office guides support its address. Executed relocation expenditure
  establishes the Kasama branch move; the old Ishii branch address is not used.
- Oarai's July 2023 newsletter reports the completed move to Oarai Elementary
  School, superseding the former fire-headquarters placement.
- Shimotsuma's fiscal 2023 results report records completed instrument relocation
  to the new City Hall, whose opening notice publishes its address.
- The joint NILIM/BRI 2011 field report directly identifies the Yaita, Nasu, and
  Sakura hosts; current municipal publications supply their addresses. Historical
  within-site descriptions are not claimed as current verified positions.
- Oizumi's municipal-authored safety emails report relocation to the new hall
  and completion on 13 March 2026. Those emails are preserved in a third-party
  archive, explicitly identified as such in the JSON. The official new-hall
  opening page publishes `群馬県邑楽郡大泉町日の出51番1号`; the former
  `55番1号` address in the older notice's header is not used.

The preceding six records retain the following evidence and qualifications:

- Nikko's fiscal 2018 expenditure detail records completed instrument-relocation
  work for the new main hall (printed pages 150–151) and new Kuriyama hall
  (printed pages 173–174). Current municipal guides publish `今市本町1番地`
  and `黒部54番地1`, respectively. The former Kuriyama Hikage site is not used,
  and no current within-site instrument position is asserted.
- Shimotsuke's library-management specification for April 2022–March 2027,
  printed page 11, explicitly lists an intensity meter at each of Minamikawachi
  and Ishibashi libraries. The specification and current municipal facility pages
  publish `田中681番地1` and `大松山一丁目7番3号`, respectively. This evidence
  is not applied to the separate Sasahara station.
- Nakagawa's fiscal 2017 results report records completed prefectural intensity-
  network relocation as part of the new hall's opening. JMA's 22 February 2018
  notice independently identifies the relocated Bato station as `0941132`;
  current municipal pages publish `馬頭555番地`. The separate Ogawa station's
  destination remains unverified.
- Mitake's earthquake-response plan explicitly places its prefectural intensity
  meter on the Town Hall grounds; the town publishes `御嵩1239番地1` for the
  existing hall. Its October 2026 temporary-office notice does not identify a
  completed instrument move. The JSON therefore identifies those documented
  grounds, not a temporary office, a room, or the future new-hall site.

The preceding thirteen records retain the following evidence and qualifications:

- Inabe's fiscal 2024 evaluation report, printed page 30 (PDF page 44), explicitly
  lists intensity-meter communication lines at the main hall and named brigade
  buildings. Its facility inventory, printed page 38 (PDF page 52), supplies
  `員弁町笠田新田111` and `大安町丹生川久下2386-1`; the current City Hall guide
  supplies `北勢町阿下喜31番地`. The contemporary Daian address supersedes the
  older `2808` entry. The separate Fujiwara station remains unassigned because
  two First Division sites are listed.
- Panasonic's primary installation case study directly identifies the outdoor
  network intensity meter at Yamagata's cable-TV station. The city's facility
  profile publishes `高富2203番地`, independently corroborated by CCN's current
  shop guide and event publication. CCN's transfer announcement documents
  succession to the municipal cable-TV business from April 2022. The record
  preserves the documented cable-TV host identity without claiming current
  municipal operation, transfer of meter ownership, or a fresh 2026 inspection.
- Taketa's earthquake plan explicitly identifies the meter within City Hall;
  its current guide publishes `大字会々1650番地`. This is not the separate
  elementary-school instrument at `1637`.
- Beppu's earthquake/tsunami plan explicitly distinguishes the prefectural meter
  on City Hall grounds from the JMA park and school instruments. The current
  City Hall guide publishes `上野口町1番15号`. A councillor's question alone was
  not treated as placement evidence.
- Hita's February 2026 plan, printed page 57 (PDF page 46 of the prevention
  volume), explicitly places meters at the main office and each regional office.
  Current municipal guides supply the five addresses. This statement postdates
  the Nakatsue and Oyama office moves in 2015 and 2016. The fiscal 2021 results
  report additionally records completed Maetsue meter relocation to its new
  office, rather than merely a proposed office move. The former office
  addresses are not used; the separate JMA sites are not assigned from this
  evidence.
- Usa's earthquake/tsunami plan, printed/PDF page 50, explicitly places meters
  at the main office and both branch offices. Its municipal guide supplies
  `大字上田1030番地の1` for the main hall and `安心院町下毛2115番地` for Ajimu.
  The already-addressed Innai record is unchanged.

The final two records in the first 37 retain the following evidence and qualifications:

- Kanzaki Chiyoda (`4121034`): JMA Technical Report No. 135, chapter 2,
  printed page 88 (PDF page 6), explicitly identifies the instrument within the
  Chiyoda General Branch Office. The current municipal office guide and
  polling-place list publish `佐賀県神埼市千代田町直鳥166番地1` for the
  Chiyoda Branch Office / Chiyoda Community Exchange Center. The March 2019
  draft reuse plan documents continued use of that building, distinguishing it
  from replacement of the separate main City Hall. The historical wall-position
  description is not asserted as a current within-site position.
- Motosu Hayano (`2121835`): the installer's primary work-history table records
  the specific prefectural intensity-meter relocation associated with Motosu's
  hall move, separately from its general disaster-communications relocation.
  JMA's 14 February 2024 code-table notice links former Mitsuhashi station
  `2121832` to Hayano station `2121835`; the municipal opening guide publishes
  `岐阜県本巣市早野255番地` for the new main hall. This is composite evidence,
  not a claim that one source supplies the complete code/host/address mapping.
  No exact instrument-transfer date is inferred from the code-table notice,
  hall-opening date, or construction period, and the former hall address is not
  used.

These records retain their evidence URLs and full qualifications in the JSON.
Descriptive English facility translations are not asserted to be official
English titles, and no new room, floor, or precise within-site position is
claimed.

### Latest saved Kanagawa additions

Four exact addresses and one facility-only identification were saved after the
Oshino/Ogori checkpoint. These are placement metadata, not changes to approved
English station names.

| Station code | Recorded host | Published address |
| --- | --- | --- |
| `1438230` | 箱根町役場 / Hakone Town Hall | 神奈川県足柄下郡箱根町湯本256 |
| `1421831` | 綾瀬市消防本部 / Ayase City Fire Headquarters | 神奈川県綾瀬市深谷中1-4-30 |
| `1430130` | 葉山町消防本部 / Hayama Town Fire Headquarters | 神奈川県三浦郡葉山町堀内2050番地の10 |
| `1421248` | 神奈川県総合防災センター / Kanagawa Prefectural General Disaster Prevention Center | 神奈川県厚木市下津古久280 |
| `1410442` | 神奈川県庁 / Kanagawa Prefectural Government Offices | Unknown; facility-only, locality precision unchanged |

- Hakone: the [town's volcano guide](https://www.town.hakone.kanagawa.jp/www/contents/1100000002068/index.html)
  and the prefectural research institute's [FAQ](https://www.onken.odawara.kanagawa.jp/volcano-geology/faq/)
  explicitly identify the Town Hall meter as the source of published JMA
  intensity. The institute's [current activity page](https://www.onken.odawara.kanagawa.jp/volcano-geology/hakone-volcanic-activity/?content_id=1)
  corroborates that host while distinguishing its own mountain sensors.
  The [official hall guide](https://www.town.hakone.kanagawa.jp/www/contents/1100000002301/index.html)
  publishes Yumoto 256. The institute's separate Yumoto 997 site is not used.
- Ayase: the [adopted procedures volume](https://www.city.ayase.kanagawa.jp/material/files/group/3/syuhohen.pdf),
  complete printed/PDF page 7, explicitly identifies an existing intensity meter
  at Fire Headquarters. The [adoption notice](https://www.city.ayase.kanagawa.jp/soshiki/kikikanrika/bosai_bohan_anzen_anshin/3/3/24888.html)
  says the revised plan was adopted on 19 May 2026 but takes effect on 1 April
  2027; it is not described as the currently effective plan or a future meter
  installation. The [facility profile](https://www.city.ayase.kanagawa.jp/soshiki/hishokohoka/locationsite/rokelibrary/publicfacility/13435.html)
  supplies the address and the new headquarters' 7 March 2020 opening, preceding
  the adopted instrument statement. Cover and complete relevant PDF page were
  text-read and visually inspected; draft discovery files were not used.
- Hayama: the [2025 fire annual](https://www.town.hayama.lg.jp/material/files/group/20/shoubounennpou7.pdf),
  printed page 72 / PDF page 88, explicitly lists one prefectural intensity-meter
  set in the operations/disaster-radio room, with the inventory dated 1 April
  2025. Cover and complete inventory page were text-read and visually inspected.
  The [current municipal statistics page](https://www.town.hayama.lg.jp/soshiki/shoubousoumu/1304.html),
  updated 31 March 2026, publishes the headquarters address. The inventory room
  may identify processing/display equipment; no outdoor sensor room or floor
  is asserted.
- Atsugi and Nihonodori: the [current prefectural plan index](https://www.pref.kanagawa.jp/docs/j8g/cnt/f5150/documents/jishin4.html)
  links the [network diagram](https://www.pref.kanagawa.jp/documents/85497/j4-1.pdf),
  printed page 743 / PDF page 1. Its explicit prefecturally installed meter-site
  box lists both 総合防災C and 県庁. The complete diagram was text-read and
  visually inspected. The [center's official profile](https://www.pref.kanagawa.jp/docs/u5r/cnt/f550/tabi-095.html)
  supplies Shimotsukoku 280. The separate Atsugi Nakamachi station was unchanged.
  For Nihonodori, the [government offices' access guide](https://www.pref.kanagawa.jp/access/index.html)
  gives a general 日本大通1 address and separate building guides, not the exact
  sensor parcel. Neither that contact address nor the diagram's separate West
  Building server label was promoted into a sensor address/building. Its exact
  address remains blank.

All five retain full source URLs and qualifications in JSON. English facility
labels are descriptive; approved Yumoto, Fukaya Naka, Horiuchi, Shimotsukoku and
Nihonodori names are unchanged. No fresh physical inspection, exact sensor move
date, or precise within-site sensor position is claimed.

### Latest saved Mie progress

- `2456131` (approved name **Mihama Atawa**): recorded 御浜町役場 / Mihama
  Town Hall at `三重県南牟婁郡御浜町大字阿田和6120番地1`. The
  [current municipal index](https://www.town.mihama.mie.jp/soshikikarasagasu/somuka/kurashinojoho/3/177.html),
  updated 4 June 2026, links the adopted March 2024
  [earthquake/tsunami plan](https://www.town.mihama.mie.jp/material/files/group/14/jisintunamibousai.pdf).
  Complete printed page 84 / PDF page 90 explicitly states that the town's
  intensity comes from the Town Hall meter. A separate official
  [facility-address inventory](https://www.town.mihama.mie.jp/material/files/group/2/011003.pdf),
  dated 1 April 2023, pairs the named hall with that address; the
  [current Town Hall page](https://www.town.mihama.mie.jp/gyoseijoho/mihamachoyakubanitsuite/index.html)
  corroborates it. The plan cover, complete relevant page and complete address
  inventory were text-read and visually inspected during research. The separate
  JMA Teradani General Park station `2456100` was unchanged. No room, sensor
  position, physical inspection or exact installation/transfer date is claimed.
- `2421637` (approved name **Shijukucho**): saved relocation evidence only.
  The [18 June 2019 JMA notice](https://xml.kishou.go.jp/20190618_jmaxml_info.pdf),
  PDF page 3, explicitly pairs former `2421630` 伊賀市上野丸之内 with current
  `2421637` 伊賀市四十九町. The code-table change took effect at noon on
  18 July 2019; this is not proof of the physical transfer date. The
  [municipal procurement index](https://www.city.iga.lg.jp/0000006028.html)
  links the [2018 relocation contract](https://www.city.iga.lg.jp/cmsfiles/contents/0000006/6028/2018001148kekka.pdf),
  which gives 四十九町外地内, not an individual sensor parcel. The
  [fiscal 2019 audit](https://www.city.iga.lg.jp/cmsfiles/contents/0000001/1299/1teikikansa.pdf),
  printed page 9 / PDF page 11, records that named project under carried-over
  hall-relocation expenses, fully spent as of 30 September 2019. Full spending
  does not establish the ground-sensor destination; network relocation can also
  concern processing/display equipment. The JMA cover/table and complete audit
  page were text-read and visually inspected; both contract pages were text-read.
  The [current plan index](https://www.city.iga.lg.jp/0000003257.html) links the
  [February 2026 earthquake plan](https://www.city.iga.lg.jp/cmsfiles/contents/0000003/3257/2602_tiiki_shinsai.pdf)
  (256 pages) and [April 2026 first appendix](https://www.city.iga.lg.jp/cmsfiles/contents/0000003/3257/2602_tiiki_si1.pdf)
  (229 pages); complete normalized-text searches found no named instrument host.
  This is not complete visual inspection. Facility/address fields remain blank,
  locality precision is unchanged, and neither the old hall parcel nor the
  current City Hall's general address was assigned.

Both saved records retain their earlier notes and URLs. Approved English/Japanese
station names, coordinates, order and all unrelated fields were preserved by the
research guards; the latest address/precision check reported zero mismatches.

The sixty-six applied guarded placement-update scripts are
`update_yorii_yokoze_intensity_addresses.mjs`,
`update_ranzan_town_hall_intensity_address.mjs`,
`update_fujimino_main_hall_intensity_address.mjs`,
`update_kasama_main_hall_intensity_address.mjs`,
`update_yuki_city_hall_intensity_address.mjs`,
`update_toride_fire_headquarters_intensity_address.mjs`,
`update_moriya_iwama_intensity_addresses.mjs`,
`update_kasama_regional_branch_intensity_address.mjs`,
`update_oarai_school_intensity_address.mjs`,
`update_shimotsuma_new_hall_intensity_address.mjs`,
`update_yaita_nasu_sakura_intensity_addresses.mjs`,
`update_oizumi_new_hall_intensity_address.mjs`,
`update_nikko_main_kuriyama_intensity_addresses.mjs`,
`update_shimotsuke_library_intensity_addresses.mjs`,
`update_nakagawa_bato_new_hall_intensity_address.mjs`,
`update_mitake_town_hall_intensity_address.mjs`,
`update_inabe_three_intensity_addresses.mjs`,
`update_yamagata_takatomi_cable_tv_intensity_address.mjs`,
`update_taketa_beppu_city_hall_intensity_addresses.mjs`,
`update_hita_main_regional_office_intensity_addresses.mjs`,
`update_usa_main_ajimu_intensity_addresses.mjs`,
`update_kanzaki_chiyoda_branch_intensity_address.mjs`,
`update_motosu_hayano_new_hall_intensity_address.mjs`,
`update_yokohama_public_works_intensity_addresses.mjs`,
`update_yokohama_fire_host_intensity_addresses.mjs`,
`update_yokohama_school_water_marina_intensity_addresses.mjs`,
`update_nerima_fire_host_intensity_addresses.mjs`,
`update_akigawa_hinatawada_intensity_addresses.mjs`,
`update_adachi_shinmei_nishiarai_intensity_addresses.mjs`,
`update_okegawa_kitamoto_hall_intensity_addresses.mjs`,
`update_awaji_gunge_ichinomiya_intensity_address.mjs`,
`update_shiso_ichinomiya_chikusa_intensity_addresses.mjs`,
`update_nagaokakyo_hall_intensity_address.mjs`,
`update_ono_amagasaki_kasai_intensity_addresses.mjs`,
`update_kamigori_hall_intensity_address.mjs`,
`update_chofu_hall_tsutsujigaoka_intensity_addresses.mjs`,
`update_kita_disaster_center_intensity_address.mjs`,
`update_nikaho_three_hall_intensity_addresses.mjs`,
`update_minamisoma_kashima_intensity_address.mjs`,
`update_kagamiishi_hall_intensity_address.mjs`,
`update_koori_yachi_hall_intensity_address.mjs`,
`update_futaba_nagatsuka_hall_intensity_address.mjs`,
`update_tama_inagi_intensity_addresses.mjs`,
`update_tokorozawa_namiki_hall_intensity_address.mjs`,
`update_satte_miyashiro_hall_intensity_addresses.mjs`,
`update_ina_chuo_hall_intensity_address.mjs`,
`update_yoshioka_shimonoda_hall_intensity_address.mjs`,
`update_hinokage_nanaori_hall_intensity_address.mjs`,
`update_ujitawara_tachikawa_hall_intensity_address.mjs`,
`update_kyoto_kita_fire_intensity_address.mjs`,
`update_kato_kotaka_tenjin_intensity_hosts.mjs`,
`update_takasago_arai_hall_intensity_address.mjs`, and
`update_nogi_marubayashi_hall_intensity_address.mjs`,
`update_chichibu_kumakicho_hall_intensity_address.mjs`, and
`update_ota_hamacho_hall_intensity_address.mjs`,
`update_oshino_shibokusa_hall_intensity_address.mjs`, and
`update_ogori_city_hall_intensity_address.mjs`,
`update_hakone_yumoto_hall_intensity_address.mjs`,
`update_ayase_fukayanaka_fire_intensity_address.mjs`,
`update_hayama_horiuchi_fire_intensity_address.mjs`,
`update_atsugi_shimotsukoku_disaster_center_address.mjs`, and
`update_nihonodori_prefectural_offices_meter_host.mjs`, and
`update_mihama_atawa_hall_intensity_address.mjs`,
`update_taito_hall_nihonzutsumi_intensity_addresses.mjs`,
`update_meguro_chuo_sumida_inventory_addresses.mjs`, and
`update_six_tokyo_fire_inventory_addresses.mjs`, all under
`tools/station_names/`. Each was dry-run and applied during research; do not
reapply them to already-populated records.

The separate `record_shinonsen_yu_placement_conflict.mjs`,
`record_doshi_kamanomae_relocation_evidence.mjs`,
`record_iga_shijukucho_relocation_evidence.mjs`,
`record_inabe_fujiwara_host_ambiguity.mjs`, and
`record_mimasaka_mirai_relocation_evidence.mjs`, and
`record_arakawa_disaster_center_continuity_evidence.mjs`, and
`record_yashio_planned_meter_transfer_evidence.mjs`,
`record_oita_maizuru_fire_bureau_continuity_gap.mjs`, and
`record_tokai_completed_meter_move_without_destination.mjs`, and
`record_three_miyazaki_historical_host_address_gaps.mjs` were also dry-run and applied
once. They change only notes and source URLs, not placement coverage. With the
subsequent Hashima provenance update, there are 97 applied guarded scripts,
comprising 82 placement and 15 provenance-only scripts.

The last full research JSON comparison against HEAD confirmed the preceding
98 changed station records. The 127 subsequent promotions and the two latest
individually verified placements give 227 cumulative promotions by arithmetic.
Changes are limited to placement and provenance fields. English and Japanese station names,
coordinates, record order and all existing source URLs are preserved. The latest
research address/precision validation reported zero mismatches. The
earlier documentation update checked the 16 newly saved placement records, their three
applied scripts and Yashio's provenance-only record/script without running any
update script. That checkpoint advanced coverage arithmetically by 8 + 7 + 1: 3,673 to 3,689
exact addresses, 687 to 671 municipality-or-ward-precision records, and 682 to 666 remaining
facility/address-research records. No coverage recount was performed. The
facility-only subset remains five. That checkpoint added four scripts
(three placement and one provenance-only) and 16 promotions. The immediately
preceding checkpoint added two saved provenance-only scripts: 84 + 2 = 86 scripts,
with zero new addresses, facilities or promotions. The preceding checkpoint added Kawasato's
placement script and the three-record Miyazaki provenance script: 86 + 2 = 88
scripts, 77 + 1 = 78 placement and 9 + 1 = 10 provenance-only; 220 + 1 = 221
promotions. Coverage advanced to 3,690 exact addresses, 670 municipality/ward
records and 665 still needing facility/address research, with five facility-only
records unchanged. No coverage recount was performed. Kawasato's latest placement
script and the previous three Saitama placement scripts are listed above in
addition to the earlier script list here; all are applied, not pending.
The preceding checkpoint added Hommachi's Yoyogi fire-branch placement script,
listed in its dedicated section above: 88 + 1 = 89 scripts,
78 + 1 = 79 placement and ten provenance-only; 221 + 1 = 222 promotions.
Coverage advances by arithmetic only to 3,691 exact addresses, 669
municipality/ward records and 664 still needing facility/address research;
the five facility-only records were unchanged at that checkpoint. Since then,
Senju's address and Akabane's facility-only identity add two promotions and
two placement scripts; Mimasaka, Onojo and Yamanakako add three provenance-only
scripts. Thus 89 + 5 = 94 scripts (81 placement, 13 provenance-only),
222 + 2 = 224 promotions, 3,691 + 1 = 3,692 exact addresses,
669 - 1 = 668 municipality/ward records, 5 + 1 = 6 facility-only records,
and 664 - 2 = 662 still without a facility or exact address. Since that checkpoint,
Ohtawara's address/provenance script and Fujisato's provenance-only script advance
94 + 2 = 96 scripts (82 placement, 14 provenance-only), 224 + 1 = 225 promotions,
3,692 + 1 = 3,693 exact addresses, 668 - 1 = 667 municipality/ward records,
and 662 - 1 = 661 still without a facility or exact address. The six facility-only
records are unchanged. No update script
was run for this documentation request and no coverage recount was performed.
Oita's continuity qualification, Tokai's move-without-destination evidence,
Yashio's planned-transfer note, Arakawa's continuity note, Shinonsen's conflict note, the Doshi/Iga relocation notes, Fujiwara's host
ambiguity evidence, Mimasaka's relocation/planned-host evidence and the three
Miyazaki historical/current-address qualifications do not affect
coverage.
This checkpoint changes only this
document and its index; it does
not build an APK, regenerate its projection, or alter the workbook or release
metadata.

### Latest search-only handoff — no further placement changes

Search-only checks remain distinct from the saved Ohtawara and Fujisato changes
above. Mimasaka's completed GIS lookup is also saved provenance; Gifu/Hashima's
latest access and relocation checks are handoff only, not additional JSON saves
or fresh verification of all earlier placements.

- **Tochigi: Ohtawara annual-report check completed; Kanuma still needs a destination.** Ohtawara's
  [FY2019 municipal annual report](https://www.city.ohtawara.tochigi.jp/docs/2019120200014/file_contents/R1shiseinennpou.pdf)
  ([municipal archive copy](https://adeac.jp/viewitem/otawara-city/viewer/viewer/ad00000006/data/ad00000006.pdf))
  printed page 61 records 大田原市震度計バリカー設置工事, 410,400 yen.
  The full relevant pages have now been read and visually checked as described
  above, without a work-site association. Honcho is saved from separate
  city-published measurement testimony; Yuzukami still needs unequivocal host
  evidence. Do not repeat the annual report as a preview-only lead.
  Kanuma's [2017 property inventory](https://www.city.kanuma.tochigi.jp/manage/contents/upload/594b64a3ab782.pdf)
  has an indexed 震度計 item among office furnishings; the complete row has
  not been inspected and could describe a display/processor. It predates
  later rebuilding and does not close `0920532` 今宮町's saved relocation gap.
  Seek the actual post-move sensor destination rather than repeat the
  previously searched 2022 committee volume. No Kanuma placement or JSON edit resulted.
- **Sano: full FAQ answer read, localities only.** The
  [2021 municipal answer](https://www.city.sano.lg.jp/soshikiichiran/sougou/toshibrandsuishin/gyomuannai/koho/6/r03/r0302/17197.html)
  names 高砂町、田沼町、葛生東、中町, but gives no host facility/address.
  The footer at 高砂町1 is not installation evidence. No promotion or JSON save.
- **Toshima Minamiikebukuro `1311631`: current adopted-plan text searches completed.**
  The [current index](https://www.city.toshima.lg.jp/514/kuse/shisaku/shisaku/kekaku/documents/documents/2303131135.html)
  supplies replacement [main part 2](https://www.city.toshima.lg.jp/documents/49964/20260714175811.pdf)
  (354 pages) and [appendix](https://www.city.toshima.lg.jp/documents/49964/20260714180512.pdf)
  (119 pages). Full whitespace-normalized native-text searches found no
  individual sensor host. Main-plan PDF page 154 describes an office display,
  electric/mechanical sensors and Tokyo-to-JMA transmission; a preceding
  main-office radio statement does not locate the sensor. The appendix had
  no instrument hits. Low-text pages were not all visually/OCR examined.
  Old SK-net TKY1160 at 生活産業プラザ in Higashiikebukuro is not this
  Minamiikebukuro station; the 2015 office opening is not meter-transfer proof.
  No promotion or JSON save; do not repeat the superseded PDF's 404.

- **Mimasaka Mirai `3321538`: named-feature lookup completed, obsolete host only.** Okayama's official
  [disaster-map entry](https://www.gis.pref.okayama.jp/pref-okayama/Agreement?IsPost=False&MapId=7&RequestPage=%2Fpref-okayama%2FPositionSelect%3Fmid%3D7)
  is accessible through its normal free-viewing agreement, without login.
  Terms were read: the seismic layer describes instrument installation places,
  but data can be dated and address search is approximate. No marker, parcel
  or coordinate inference is permitted. The map's public layer tree identifies
  `震度情報NWS`, layer `26`, field set `324`, category
  `26-125-1-1006`, with open-data download enabled. The selected named search
  returned feature `4897-26`, 美作市役所 at 美作市栄町38-2, whose full attributes
  were read and saved in provenance. The 美来 all-attribute search returned
  zero records. This is the former site, not current Mirai placement. The seismic layer's
  currency has not been established; the shelter layer's March 2023 date is
  not its date. The successful normal endpoint was `InfoSearch/Search`,
  `mtl=26`, `mcl=26,125,1,1006`, `skwt=1` for facility-name 美作 and
  `skwt=0` for all-attribute 美来. `Map/GetAttribute` returned no further record;
  that does not erase the named-search attributes. The public bundle is
  `/v/common/Scripts/bundles/scripts.plugin.js`; the map root is
  `https://www.gis.pref.okayama.jp/pref-okayama/`.
  Normal agreement flow is GET `Agreement`, POST `Agreement/Agree` with
  `MapId=7`, then GET `Map?mid=7`, retaining only ephemeral viewing cookies.
  A named current host and independently published address are required before
  saving; an old Sakaemachi record or the new hall's contact address alone
  cannot establish the completed meter placement. Do not bulk-import the map.
- **Funabori `1312352`: no continuity proof.** The dated public inventory calls
  the host 江戸川消防署船堀出張所, while the current
  [Kasai Fire Station guide](https://www.tfd.metro.tokyo.lg.jp/fs/kasai/index.html)
  names 葛西消防署船堀出張所 at 船堀6丁目11番17号.
  The station history (new Kasai headquarters in August 2000 and a Funabori
  special unit in December 2004) and the ward facility guide do not explicitly
  establish branch/meter continuity or a completed transfer. The metropolitan
  organization rules inspected do not list the individual Funabori branch;
  their general effective-date clause is not transfer evidence. No promotion.
- **Ota Kamata `1311130`: instrument identity remains uncertain.** The public
  SK-net Tokyo-government inventory names 大田区役所 for `TKY1110` with a
  地下４階 remark. The current hall guide publishes 蒲田5-13-14, but the
  basement instrument must not be assumed to be this JMA reporting meter.
  The 30-page 2020 disaster-information-system basic plan lists five ward
  instrument locations only as a count; inspected text portions do not name
  the individual host. This was not a complete visual examination. No promotion.
- **Fukushima adopted plans: native-text searches completed without new hosts.**
  [Tamura's current plan index](https://www.city.tamura.lg.jp/soshiki/8/tamura-tiikibousaikeikaku2.html)
  supplies the March 2026 plan (642 pages) and appendix (63 pages); complete
  PDFium text searches found only generic network/reference material, not
  named branch hosts. [Motomiya's July 2022 plan](https://www.city.motomiya.lg.jp/soshiki/38/79.html)
  (328 pages) and appendix (134 pages), Otama's March 2021 plan (359 pages),
  and Samegawa's March 2023 plan (308 pages) likewise gave no named host in
  full native-text searches; Samegawa's 37-page appendix only had the intensity
  scale. Otama's 57-page appendix and Mishima's 121-page plan / 64-page
  appendix had web-text checks, not complete native-text/visual inspections.
  These are text-search negatives, not proof that every scanned page lacks
  evidence. Seek direct installation/maintenance or transfer sources next.
- **Akita: Noshiro and Yokote text checks completed.**
  [Noshiro's adopted plan index](https://www.city.noshiro.lg.jp/kurashi/bosai-shobo/chiiki-bosai-keikaku/25454)
  supplies the 134-page earthquake volume and 234-page appendix. Complete
  PDFium text searches found a count of five city instruments and a prefectural
  location map (PDF page 11 / printed 389), but no five-host table or direct
  host for Futatsuimachi Kamidai `0520233`. The office contact address is not
  instrument proof. [Yokote's March 2026 plan](https://www.city.yokote.lg.jp/kurashi/1001136/1001183/1002952.html),
  earthquake volume `r0803-3.pdf` (40 pages) and appendix
  `siryou-honbun-r804.pdf` (469 pages), was fully searched as native text;
  hits were generic early-warning/rain-gauge material, not seismic hosts.
  Do not repeat these as uninspected leads. Kamikoani's plan index was opened
  but its PDF was not recovered or searched. The Akita 2017 network tender's
  site inventory remains unrecovered; budget aggregates are not the inventory.
- **Ebino `4520930`: qualify the former uninspected-appendix handoff.**
  From the [April 2025 plan index](https://www.city.ebino.lg.jp/gyosei_shisei/keikaku_seisaku/2087.html),
  the 61-page laws/rules and eight-page transport/public-facility appendices
  were fully native-text searched without host evidence. The 181-page agreement
  PDF (`009`, approximately 16.5 MB) was downloaded into memory and searched
  using two extractors, but most pages are image-only: no conclusive whole-volume
  visual/OCR search has been done. Inspect scanned agreements selectively or
  find a direct municipal instrument source. K-NET MYZ009's City Hall parcel
  remains evidence for a different station, not the municipal reporting meter.
- **Other completed checks:** the Panasonic Yamagata case concerns already-saved
  Takatomi `2121532`, not remaining Daimon `2121531`. Do not reuse it for Daimon.
  Gifu's third-party maintenance attachment remains registration-gated; the
  official public system is login-free, with weekday hours documented below.
  No access bypass or registration was attempted. No station source, placement or count changed
  from these search-only checks. Research evidence temporary files have been
  removed; no temporary PDF/image cleanup remains pending.

### Earlier research completion log (retained)

- Mimasaka `3321538` (Mirai): saved notes and four evidence URLs in the JSON
  using `record_mimasaka_mirai_relocation_evidence.mjs`, dry-run and applied
  once during research. The [JMA code-change notice](https://xml.kishou.go.jp/20250624_jmaxml_info.pdf),
  complete PDF page 4, pairs former `3321533` Sakaemachi with Mirai as relocated
  observations. Page 2's 24 July 2025 at 12:00 is the code-table update time,
  not the instrument move. The [December 2025 Okayama report](https://www.data.jma.go.jp/okayama/jishin/geppou/202512.pdf),
  complete printed page 5 / PDF page 6, records Sakaemachi ending on 4 May 2025
  at 09:00 and Mirai starting on 17 June 2025 at 16:15. Both complete evidence
  pages were text-read and visually inspected. The public nine-page
  [basic-design summary](https://www.city.mimasaka.lg.jp/material/files/group/6/kihonnsekkeigaiyou.pdf)
  has a visually checked September 2022 cover; complete drawing A-03 / PDF
  page 5 was visually inspected and explicitly labels 地震計 on the planned
  new City Hall grounds. The [publication page](https://www.city.mimasaka.lg.jp/shisei/shiyakusho/new_chosha/shinchoshakensetsu/3717.html)
  describes a basic design preceding detailed implementation design. This is
  planned-host evidence only: no public as-built drawing, completed transfer
  record or current host inventory has yet tied the installed reporting meter
  to that site. Facility/address fields remain blank; neither the old parcel
  nor the new hall's general contact address was assigned. Research validation
  preserved all names, coordinates, row order, unrelated fields, prior notes
  and URLs, with zero address/precision mismatches. This documentation update
  only inspected the saved record/script; it did not rerun the applied script.
- Saga: the complete normalized text of the [FY2018 annual report](https://www.pref.saga.lg.jp/kiji00367810/3_67810_134830_up_ejb3cqt6.pdf)
  (113 pages) was searched. Complete PDF page 109 / printed page 101 contains
  table 41-3's aggregate network diagram, not individual meter hosts. The
  contents identifies table 41-2 as radio-communications facilities, not a
  seismometer inventory. No placement was saved. The FY2026 tender appendix
  previously recorded below is also aggregate/blank forms; its specification,
  diagram and live parent endpoints returned 404. Do not repeat the annual
  report or treat communications-office addresses as ground-sensor hosts.
- Kasuga `4021831` (Haramachi): the complete normalized text of the official
  [appendix](https://www.city.kasuga.fukuoka.jp/_res/projects/default_project/_page_/001/003/203/050902siryou.pdf)
  (424 pages) and [earthquake volume](https://www.city.kasuga.fukuoka.jp/_res/projects/default_project/_page_/001/003/202/0509jishin.pdf)
  (171 pages) was searched. Hits were generic intensity/early-warning
  definitions, not a direct individual host. The current official plan index
  was checked; no facility/address was assigned from the shared Haramachi
  locality. These were text searches, not complete visual inspections.
- Sumida: the [March 2026 plan index](https://www.city.sumida.lg.jp/kuseijoho/sumida_kihon/ku_kakusyukeikaku/bousaiplan_r2.html)
  was checked. Complete normalized-text searches of the 30-page information
  [appendix](https://www.city.sumida.lg.jp/kuseijoho/sumida_kihon/ku_kakusyukeikaku/bousaiplan_r2.files/05bessatu2026.pdf)
  and 18-page communications [chapter 7](https://www.city.sumida.lg.jp/kuseijoho/sumida_kihon/ku_kakusyukeikaku/bousaiplan_r2.files/09honsatu2026.pdf)
  yielded no individual host; the latter only mentions the fire-service
  network generically. This does not claim the entire plan was searched or
  visually inspected. A separate building-response sensor installation at the
  ward office is not proof of the regional reporting station's host.
- Chuo: complete text searches of the 454-page [adopted main plan](https://www.city.chuo.lg.jp/documents/2898/r6honpen.pdf)
  produced no usable individual host, but the Japanese text layer is partly
  misencoded. This is not a definitive absence finding or a complete visual
  inspection. The cleaner alternate revision material and appendix remain
  uninspected leads below. Generic system-renewal budgets identify no host.
- Fukushima / Izumizaki: complete normalized-text searches of the 355-page
  main plan and 53-page appendix found only generic observation information,
  not an individual meter host. No placement was saved. Seek an installation
  inventory or completed relocation record rather than repeating those volumes.
- Other Tokyo checks supplied no new placement: Minato's own City Hall meter
  is explicitly distinct from the JMA-reported intensity and does not identify
  the Minami-Aoyama or Shirokane hosts. Shinjuku's four-meter article remains
  aggregate information. The 2021 Tokyo Gakugei paper's old Kokubunji/Koganei
  hosts must not overwrite already-addressed, relocated current stations.
  A 2006 reference to Shibuya's old hall meter does not establish continuity
  at the redeveloped/current hall. Already-covered Dazaifu and Sagamihara
  records were left unchanged.

### Research retained from the preceding documentation checkpoint

- Saved Fujiwara evidence is detailed below. This is a provenance-only update,
  not a newly verified placement or an unresolved English name.
- Akita: Ikawa's complete [main plan](https://www.town.ikawa.akita.jp/uploaded/attachment/2126.pdf)
  (270 pages) and [appendix](https://www.town.ikawa.akita.jp/uploaded/attachment/2127.pdf)
  (154 pages) were searched in normalized text. The hits concern prefectural
  maintenance, early warning, weather instruments or generic definitions, not
  an individual reporting-meter host. Mitane's 74-page `ccccc.pdf` similarly
  supplies localities/generic information, not the missing hosts. Kosaka's
  current March 2025 earthquake-plan link was recovered at
  `material/files/group/2/7-5_kosakamachi_tiikibousaikeikaku_jishinsaigaitaisaku.pdf`;
  the older municipal-hall observation is not a current bundled station. The
  historical Kitaakita Ani Ginzan branch observation is also absent from the
  current catalogue; the four current Kitaakita records already have addresses.
  Do not add off-catalogue stations or repeat these completed checks. No Akita
  placement was saved; the 2017 network-update site inventory remains a lead.
- Gifu: complete normalized-text searches of Hida's February 2026 plan
  `33515.pdf` (303 pages), Takayama's July 2026 adopted earthquake/general
  volumes `chiboukei2026jishinn.pdf` (280 pages) and
  `chiboukei2026ippann.pdf` (348 pages), and Gero's `22669.pdf` appendix
  (303 pages) found no new direct host for the unfilled stations. These are
  completed text searches, not complete visual inspections. Seek installation
  inventories or completed relocation evidence instead of repeating them.
- Chiba: the current [prefectural earthquake plan](https://www.pref.chiba.lg.jp/bousai/documents/r7honpen2.pdf)
  (258 pages), complete text of printed 地-2-63 / PDF page 76, describes
  pre-merger main-office buildings/grounds as the **basic** placement policy,
  with existing instruments used where appropriate. The historical
  [plan](https://www.pref.chiba.lg.jp/bousai/documents/3-02.pdf)
  (221 pages), printed 地-2-61 / PDF page 73, predates later upgrades and moves.
  Neither establishes today's host for an individual unfilled branch station.
  The [network overview](https://www.pref.chiba.lg.jp/bousai/saigaitaisaku/jouhou/shindo.html)
  is also not an individual host inventory. No branch placement was promoted
  from this general rule. The relevant plan pages were text-read, not visually
  inspected in this pass.
- Narita: the [official plan index](https://www.city.narita.chiba.jp/anshin/page070300.html)
  links the [common volume](https://www.city.narita.chiba.jp/content/000195809.pdf)
  (120 pages) and [appendix](https://www.city.narita.chiba.jp/content/000142083.pdf)
  (660 pages). Complete normalized-text searches found only generic network
  equipment updates in the common volume, and no instrument-host hits in the
  appendix. Neither identifies the hosts for `1221134` or `1221135`; no
  placement was saved. Do not repeat these two completed volume searches.
- Mimasaka `3321538`: the public [29 June 2023 construction-committee material](https://www.city.mimasaka.lg.jp/material/files/group/6/chousyasiryou22.pdf)
  (eight pages) was searched; complete PDF page 3 was text-read. PDF page 2
  explains that detailed designs require a password request to the city, and
  page 3 lists the protected design categories. No direct instrument host was
  found. Do not bypass the restriction or contact the city without authority.
  The public basic-design summary linked from the
  [official design page](https://www.city.mimasaka.lg.jp/shisei/shiyakusho/new_chosha/shinchoshakensetsu/3717.html)
  was subsequently inspected as detailed above; its planned layout still
  needs completed-placement evidence. The
  [24 June 2025 JMA code-change notice](https://xml.kishou.go.jp/20250624_jmaxml_info.pdf)
  was subsequently inspected and saved as relocation provenance, not a host
  assignment. The general City Hall contact address at 美来1番地 does not by
  itself identify the sensor host. The previously checked JMA observation
  start/stop dates remain recorded below.
- Fukushima: the latest general installation-information page and prefectural
  network-diagram previews do not identify individual hosts. The statement that
  **most** prefectural meters are on municipal-office grounds is insufficient
  for a specific station. The next municipal-source batch was selected but not
  completed: Fukushima Iino/Goronaicho, Sukagawa Hachimancho, Tamura's branches,
  Date, Motomiya and remaining village/town sites. No new Fukushima placement
  or provenance was saved in this pass. Use direct installation inventories or
  completed relocation records, not the unavailable procurement system.

Unfinished research to resume, not completed placements:

- Superseded Tokyo leads: Meguro's [FY2019 priority
  budget](https://www.city.meguro.tokyo.jp/documents/2262/si_04.pdf) previews an
  intensity-meter replacement; Taito's [FY2024 disaster-meeting material](https://www.city.taito.lg.jp/bosai/houshin/kaigi/index.files/siryou0628.pdf)
  previews a generic system diagram. Meguro Chuocho and Taito Higashi-Ueno /
  Senzoku are now saved from the direct sources documented above; these older
  budget/meeting previews need not be repeated. A manufacturer's Chuocho
  contact address is not the station host.
  Chuo's cleaner [revision material](https://www.city.chuo.lg.jp/documents/2712/04r6shusei.pdf)
  and [appendix](https://www.city.chuo.lg.jp/documents/2898/r6siryouhen.pdf) are
  now text-searched without direct host proof, retaining encoding limitations.
  Ota's
  [2023 contract summary](https://www.city.ota.tokyo.jp/jigyousha/keiyaku/nyusatsukanshiiinkai.files/0501soukatuhyou.pdf)
  previews a meter replacement but no host. A third-party November 2019 Akabane
  Fire Station relocation notice needs the official original and completed
  placement evidence. Display-panel relocation contracts are not sensor moves.
  Yoshinogari's [FY2026 budget](https://www.town.yoshinogari.lg.jp/material/files/group/6/R080100.pdf)
  previews a meter-relocation allocation on printed page 145, not a completed
  host assignment; seek the public work specification and completion record.
- Current search handoff — Mie, **unfinished leads separate from the saved
  Mihama placement and Iga provenance above**: the indexed [2019 contract list](https://www.pref.mie.lg.jp/common/content/000863144.pdf)
  and [large-contract summary](https://www.pref.mie.lg.jp/common/content/000863528.pdf)
  identify 三重県計測震度計等更新工事, 津市広明町13番地ほか78箇所,
  contracted on 7 October 2019 to Japan Radio's Chubu branch, with work through
  19 March 2021. These PDFs have not yet been fully read. Recover the original
  tender specification/site inventory; the contract's lead-site address and
  aggregate scope are not individual sensor addresses. The indexed
  [24 June 2008 prefectural committee record](https://www.pref.mie.lg.jp/KENGIKAI/27408009644.htm)
  was subsequently fully text-read: the questioner names a City Hall meter,
  while the response discusses grounds generally. Current Toba meter continuity
  remains unproved. Complete normalized-text searches of the March 2025 plan's
  [68-page appendix](https://www.city.toba.mie.jp/material/files/group/6/s06bkhonbun01.pdf)
  and [132-page response volume](https://www.city.toba.mie.jp/material/files/group/6/aq06bk30.pdf)
  found no instrument-host hits; these were not fully visually inspected.
  Do not assign today's hall address to `2421132` from the historical discussion.
  Tsu `2420145` (Hisai Myojincho) has
  only a third-party copy of a 2013 fire-dispatch construction specification as
  a lead; recover the official original and an explicit meter-host link before
  using the dispatch center's address. Generic prefectural committee discussion
  of municipal grounds, radio-network host lists, and already-addressed Kyoto
  University field-survey sites supply no new placement proof. The earlier
  Fujiwara and Yokkaichi leads below remain open. The complete normalized text
  of [Tsu's 2026 fire annual](https://www.info.city.tsu.mie.jp/_res/projects/default_project/_page_/001/003/221/syoubounennpoureiwahachinenn.pdf)
  (66 pages) and [Nabari's 2026 fire annual](https://www.city.nabari.lg.jp/s068/030/010/010/030/R8nennpou00.pdf)
  (47 pages) yielded no hits for 震度計, 地震計 or 計測震度. These were not
  complete visual inspections. The new central dispatch center's address is
  not a verified meter placement; Nabari `2420830` remains without a proven host.
- Remaining Kanagawa follow-up: complete normalized extracted-text searches of
  [Ebina's 2024 fire annual](https://www.city.ebina.kanagawa.jp/_res/projects/default_project/_page_/001/007/801/2024nennpou.pdf)
  (96 pages), [Zama's March 2026 appendix](https://www.city.zama.kanagawa.jp/_res/projects/default_project/_page_/001/012/416/R8.3_siryo.pdf)
  (142 pages), and [Zama's 2024 fire annual](https://www.city.zama.kanagawa.jp/_res/projects/default_project/_page_/001/012/552/14.pdf)
  (129 pages) yielded no instrument-host hits. This is not a claim of complete
  visual inspection. The prefectural diagram's other municipality labels are
  not named facilities; do not assign ordinary office addresses to them.
  Aikawa's obsolete `R6nenpou.pdf` returned 404, but its
  [current index](https://www.town.aikawa.kanagawa.jp/soshiki/syoubouhonbu/syoubou/soumu/info/1422277535815.html)
  was subsequently recovered and its [94-page annual](https://www.town.aikawa.kanagawa.jp/material/files/group/31/R7nenpou.pdf)
  completely normalized-text searched without instrument-host hits; not a full
  visual inspection. Remaining facility/address
  gaps are `1421530`, `1421631`, `1432130`, `1434131`, `1434230`, `1436631`,
  `1438331`, `1440131` and `1440230`. Ninomiya `1434230` has historical
  fire-station installation leads in the [2017 prefectural response](https://admin.c2-kanagawa.jp/wp-content/uploads/2025/11/h29-ken_syotijyoukyou.pdf)
  and [2015 original article](https://www.taro.org/2015/06/post-1610.php).
  The original article has now been read in full: it says the prefecture installed
  the meter at the fire station in 2010 and identifies 中里, but remains historical.
  The 2017 response's complete relevant page remains uninspected.
  The [current fire-building refurbishment notice](https://www.town.ninomiya.kanagawa.jp/0000002514.html)
  was read in full: it gives 中里711-1, planned August 2024–January 2026 works,
  continued fire operations on the grounds, and office return on 2 June 2025.
  It is not itself proof of sensor continuity or transfer. The public
  [SK-net Kanagawa inventory](http://www.sknet.eri.u-tokyo.ac.jp/OBS/obs_kanagawa.html),
  heading updated 10 July 2010, was also checked: the selected AIK, EBN, KIS,
  KYK, MNZ, NNM, OIS, SMK and ZAM rows have blank installation-facility columns.
  Their coordinates are not host-address evidence. The Onken facility directory
  describes a separate research network, not proof of these municipal hosts.
  No placements resulted. Kiyokawa disaster-HQ
  rooms, Kaisei shaking complaints and a water-utility sensor in another Oiso
  locality are not reporting-meter host evidence.
- Fujimi `1123530` (Tsuruma): the original field-photo article
  [十数年ぶりに富士見市へ（前篇）](https://yumeid.com/futa-blog-matiaruki-saitama-009/)
  was fully text-read and describes a cover marked 計測震度計 on the City Hall
  grounds. The author's connection to published intensity is speculation, not
  proof. The original photo URL was recovered but the image remains visually
  uninspected. The new-hall specification (13 pages), March 2024 basic plan
  (97 pages), site building/work list and Q&A (18 and 6 pages) supplied no direct
  reporting-meter destination. The procurement notice says detailed survey
  drawings are distributed on physical media at the office, not as an inspected
  public download. The March 2025 plan (314 pages) and March 2026 appendix
  (159 pages) likewise supplied no host. Planned hall rebuilding is not a completed
  instrument relocation. Do not assign Tsuruma 1800-1 from the hall address alone.
- Kanuma `0920532` (Imamiyacho): the indexed March 2020 committee record
  `5e814af3a7c71.pdf` explicitly describes a prefectural meter beside the main
  hall's south parking area and discusses moving it during rebuilding, but
  direct retrieval returned 404. The destination and continuity remain unknown.
  The September 2022 record `6417d646dcd3c.pdf` (72 pages) was subsequently
  text-searched and PDF page 15 fully read: it discusses moving five systems,
  including the prefectural intensity network, in fiscal 2023 but does not
  establish the sensor destination. No host/address was saved.
- Completed latest Saitama text searches: Hidaka's current linked general,
  earthquake and appendix volumes (50/222/244 pages); Yoshikawa's complete
  March 2024 plan (720 pages); Kawajima's `30sinnsai.pdf` (90 pages); and
  Sugito's March 2022 plan/appendix (531/160 pages) yielded no direct host for
  the missing stations. This was full extracted-text searching, not a claim
  to have visually inspected every scanned page. Kawajima's separate appendix
  files remain uninspected. Sugito's 23 April 2024 restoration notice also
  names no host. JMA's 30 August 2018 XML notice supplies codes/localities and
  relocation dates, not a new facility/address for these gaps.
  Subsequent complete text searches of Sakado's February 2025 plan/appendix
  (208/272 pages), Nagatoro's adopted March 2023 whole plan including appendix
  (546 pages), and Chichibu's 136-page appendix supplied no further host.
- Shiraoka follow-up: the councillor's 17 June and 1 August 2026 articles were
  subsequently fully text-read. They confirm installation progress/completion,
  but identify no host; they do not resolve the official-notice gap below.
  Saitama's 2022 network-rebuild tender
  and 2025 maintenance listing likewise have no inspected official host inventory.
- Completed Tochigi text searches: Shioya's adopted March 2025 common,
  earthquake-response and appendix volumes (122/40/127 pages); Motegi's
  December 2025 plan/appendix (330/91 pages); and Ichikai's linked plan/appendix
  (349/138 pages) supplied generic network material, not direct hosts. Tochigi
  City's current `70717.pdf` agreement names generic government buildings and
  includes the fire headquarters, without an individual station-site schedule;
  it does not justify assigning all six remaining stations to branch offices.
- Other completed negative checks: Miki's current `58709.pdf` plan (252 pages)
  identifies already-covered sites, not the missing Yokawa host; its
  `50078.pdf` appendix (76 pages) supplied none. Gojo's earthquake/appendix
  volumes (114/193 pages) supplied no Okaguchi host. Himeji's `hyouka4.pdf`
  evaluation (61 pages) gives network totals/equipment, not individual hosts.
  The recovered seven-page January 2010 Kyoto report in the National Diet
  Library gives station labels/providers only. Do not repeat these as
  uninspected host inventories.
- Earlier Saitama leads, now superseded: `1122930` (Wako Hirosawa), `1122730`
  (Asaka Honcho), and `1121931` (Ageo Honcho) are completed in the saved batches
  above using the explicit installation inventory plus independent addresses.
  Tokorozawa Namiki is also
  completed above from explicit council answers, not the earlier budget preview.
  Wako's official intensity FAQ, updated 18 January 2024, confirms one reporting
  point but names no host; its Hirosawa 1-5 department contact is not placement
  evidence.
  The public Saitama installation inventory has now been recovered and used;
  do not repeat that discovery search. Third-party tender listings and generic
  prefectural plan passages remain discovery leads, not verified inventories.
- Kawaguchi `1120333` (Angyo Ryoke): a third-party November 2023 tender title
  names an intensity-meter replacement/relocation at the East Fire Station's
  Angyo Branch. The listing and a March 2024 maintenance listing were retrieved,
  but no official supporting source or verified completed destination was
  recovered. Do not assign a facility from the tender title alone or repeat
  the same unsuccessful listing extraction.
- Higashichichibu `1136930` (Mido): an indexed new-hall mechanical drawing
  mentions a meter move, but `8998_51706_misc.pdf` returned 404 and was not
  fully inspected. The official construction update reports steelwork underway
  in August 2026 within works scheduled through August 2028, not a completed
  instrument move. Recover official drawings or completed relocation evidence;
  do not assign the current hall address merely from its contact details.
- Completed JMA Kobe follow-up: September–December 2020 monthly reports were
  checked. September's memo describes generic installation standards; October
  names the already-addressed Kobe meteorological office; November concerns
  historical observations; December supplies no additional host. The August
  report's Kamigori caption was already applied to `2848131`; do not reapply it
  or repeat these adjacent-report checks as unfinished leads.
- Kato Tojo `2822833`: the 14 November checkpoint resolves the published host
  address to Tenjin 123. The meter's position within the site remains unverified.
- Completed Yoshioka follow-up: all four current appendix volumes were checked;
  the volume-1 agreement now supports the saved placement above. No separate
  equipment schedule was recovered. Do not repeat the former uninspected-draft
  lead or redownload all four large volumes merely to rediscover that agreement.
- Completed Hyogo negative checks: Kobe's current earthquake-plan volume
  `20260326112303.pdf` (95 pages) and general-plan volume `20260326112227.pdf`
  (239 pages) were searched in full for instrument/observation terms. They did
  not identify hosts for the unfilled municipal stations. Toyooka's official
  14 February 2024 council document `bousai06.02.14.pdf` was searched, with the
  relevant full pages read; its explicit Sakuramachi observatory reference is
  already covered, not evidence for the five unfilled municipal sites. Generic
  Kobe fire-facility addresses and Himeji's aggregate counts remain insufficient.
- Mimasaka `3321538` (Mirai): JMA Okayama's complete six-page December 2025
  report `202512.pdf`, final-page footnote, confirms that the former Sakaemachi
  observation ended at 09:00 on 4 May 2025 and Mirai began at 16:15 on
  17 June 2025. It does not name a host or address. Do not assign the new City
  Hall merely from its locality or the pre-move prefectural inventory. The
  apparent current procurement PDF `1024648_9899255_misc.pdf` and its parent
  page returned 404; no current installation inventory was inspected there.
- Completed Kyoto negative checks: Fukuchiyama's 2009 fire annual-report diagram
  `15795.pdf`, PDF page 61, was fully read and visually inspected; branch labels
  are telephone connections, not meter hosts. Its July 2026-published fiscal
  2025 annual report `87257_154090_misc.pdf` was searched in full without an
  intensity-meter hit. Do not infer the three unfilled branch hosts from that
  old diagram. The Kyoto University field-photo table's useful other hosts were
  already recorded; Ujitawara's old Araki location is superseded above.
- Kyoto source recovery: the old `siryou1.pdf` endpoint returns 404. Use the
  official disaster-plan index and public e-book library instead. The current
  `bk-siryou02` viewer exposes public `data/page.txt`, `data/txtsearch.txt` and
  `pdf/NNNN.pdf` pages; its observation inventory is page 38 (`0038.pdf`). The
  other listed sites are already covered; do not reapply them.
- Miyazaki follow-up: Hinokage is completed above. The other focused municipal
  searches and the 233-page 2016 JMA disaster-report search did not identify
  additional missing hosts. Generic hall addresses and planned/recent hall moves
  do not establish meter continuity. Kagoshima's three earlier facility-only
  records still lack verified current addresses: demolished former Shishijima
  and Ikarajima centers require site-continuity evidence, and Yoro Assembly Hall
  is not proven identical to the center published at parcel 383.
- Sosa `1223532` (Imaizumi): the complete 539-page official February 2023
  [combined disaster plan](https://www.city.sosa.lg.jp/data/doc/1678429704_doc_119_0.pdf)
  was searched for intensity-meter and seismometer terms. Relevant hits concern
  gas/railway sensors and generic prefectural network descriptions, not the
  municipal reporting station's host. Do not repeat this completed negative check.
- Maebashi `1020130` (Otemachi): an indexed fiscal 2026 City Hall operations
  specification mentions seismometer maintenance among exclusions, but its
  official PDF returned 404 and was not inspected in full. The preview alone
  does not distinguish a reporting meter from a building instrument; no host
  was assigned. Subsequently, the complete 696-page April 2026 disaster-plan
  appendix was searched; its agreement/equipment pages 173–176 describe generic
  city equipment, not a named reporting-station host inventory. The 227-page
  2011 field-report mirror's chapter 3 was also searched for Gunma hosts; the
  relevant named placement was already recorded, and its deployment-municipality
  list is not a host inventory. Do not repeat these completed negative checks.
- Tokyo follow-up: Shinjuku's 2 March 2026 official article gives four-meter
  totals, not individual hosts. A third-party 2019 Fussa Fire Station relocation
  tender preview names Fussa 1072 plus another site, not a verified completed
  destination for `1321852`; recover official relocation evidence before
  assigning it. Higashimurayama search material did not identify a direct host.
  A Fuchu City Hall host result concerned Hiroshima, not Tokyo; it must not be
  applied to `1320631`. No promotion was made from these checks.
- Iwaki `0720433` (Taira Umemoto): the 2011 national field-report lead names
  City Hall grounds but reports instrument damage, and JMA's November 2011
  change concerns earlier codes `0720431` to `0720432`. Establish continuity
  through the later move to current code `0720433` before assigning that host.
  The field-report PDF was not fully downloaded; this remains a discovery lead.
- Nantan's linked response and prevention chapters and April 2024 appendix were
  searched for intensity-meter hosts. The appendix's only meter reference is
  generic intensity information, not a facility inventory; no promotion was
  made. The response chapter has now also been checked without a specific host.
  Sonobe `2621336`
  needs direct evidence for its post-2024-move host. Recover current links from
  `https://www.city.nantan.kyoto.jp/www/gove/135/008/000/index_1006755.html`;
  the older indexed appendix returned 404 and should not be retried unchanged.
- Nagahama `2520340` (Hachiman Higashicho): the published City Hall address
  alone does not identify the meter host. Seek direct installation or completed
  instrument-relocation evidence; do not assign the hall from locality alone.
- Awaji Shizuki and Minamiawaji Minato have explicit 2013 field-survey hosts,
  but their former offices were subsequently demolished or redeveloped. Confirm
  instrument continuity before using a replacement facility or its address.
  Himeji's current meter page supplies aggregate counts, not individual hosts;
  its equipment image is a photograph, not a placement diagram.
- JMA's July 2024 and November 2022 XML code-change notices were checked but
  contain codes and names, not host addresses. Find their corresponding direct
  placement/address notices if continuing that route; do not redo the already
  applied July 2023 address-notice batch or infer hosts from code changes.
- Saitama City's earthquake plan directly describes instruments at city/ward
  offices, but supplies no individual host-to-station inventory for the nine
  unfilled city records. Do not apply this generic statement to all nine.
  Omiya and Iwatsuki station localities differ from current office localities;
  Minami also needs relocation continuity rather than an address-only match.
  Omiya's fiscal 2018 proposed relocation budget and fiscal 2019 generic
  relocation-results statement do not yet establish the named current host.
  The relevant plan is
  `https://www.city.saitama.lg.jp/001/011/015/003/001/p018122_d/fil/shinsaitaisaku.pdf`;
  PDF pages 27 and 45 were fully text-read. No promotion was made.
- Current Katori and Minamiboso earthquake plans/appendices were searched for
  instrument-host statements after recovering replacement links from their
  official parent pages. They supplied generic network/response information,
  not direct hosts. Chiba's 2002 annual-report installation table concerns a
  different strong-motion network, not the missing municipal reporting stations.
  No promotion was made from these sources; do not repeat the obsolete PDF
  downloads that returned 404.
- `1312153` (Adachi Senju Nakaicho): the 2005 ward newsletter predates Senju
  Fire Station's February 2010 move. Confirm the instrument moved before using
  the current station address. Chofu's two former leads are now completed above
  after recovery of the full relevant cached source text, not from its preview.
- Fukushima's 2024 network-upgrade tender gives aggregate scope, not an inspected
  site inventory. Its original public document-viewing system is reported down
  by the prefecture's 8 October 2026 notice, with no restoration date; use the
  agency's announced alternative publication route rather than repeatedly
  retrying that system. Yurihonjo's April 2026 plan search yielded no named
  instrument hosts. The LASCOM 2011 instrument photograph belongs to the
  already-addressed Nihonmatsu Iwashiro section, not the following Motomiya
  section; it supplies no new placement.
- `2421437` (Inabe Fujiwara): complete normalized text of PDF pages 44 and 52
  in the [fiscal 2024 evaluation report](https://www.city.inabe.mie.jp/_res/projects/default_project/_page_/001/014/543/r6zimuzigyouhyouka02.pdf)
  (362 pages, published August 2025) was read. The instrument-line inventory
  names 藤原第1分団詰所, but the same report's detailed brigade-facility inventory
  still lists two First Division sites, `藤原町市場125-4` and `藤原町坂本56-3`.
  Thus the ambiguity is not limited to the earlier fiscal 2019 inventory. These
  complete pages have now been rendered and visually inspected, and their
  evidence was saved to this station's JSON note/source URLs only. Printed
  page 30 / PDF page 44, form dated 25 July 2025, item 5, explicitly lists
  藤原第１分団詰所 among four instrument-line hosts. Printed page 38 / PDF
  page 52 lists five detailed Fujiwara brigade facilities despite a summary
  saying three; that discrepancy does not establish which building closed.
  Neither the 市場 locality nor a candidate building's address resolves the
  meter-bearing site. Facility/address fields and locality precision remain
  unchanged. Discovery previews of the
  [eighth administrative-reform committee material](https://www.city.inabe.mie.jp/_res/projects/default_project/_page_/001/014/851/gyoukaku8siryou.pdf)
  and [2024 design-contract result](https://www.city.inabe.mie.jp/_res/projects/default_project/_page_/001/014/162/170.pdf)
  suggest consolidation/new brigade premises; full relevant context and completed
  meter-transfer evidence remain unchecked. A design contract or planned closure
  is not a completed relocation. No Fujiwara placement was promoted;
  the other three Inabe placements are completed above.
- Akita discovery handoff: seek the original 2017 prefectural network-update
  tender/site inventory, not just aggregate budget amounts. Search previews of
  the [FY2016 budget](https://www.pref.akita.lg.jp/uploads/public/archive_0000071819_00/H28tousyo-gaiyou2.pdf)
  and FY2017 budget identify system-design/update spending, not individual hosts;
  relevant budget pages were not read. Kosaka's current official plan link has
  now been recovered, and Ikawa's main plan and appendix text searches are
  complete without host proof; see the completed-research checkpoint above.
  Do not retry the obsolete Kosaka PDF or repeat the two Ikawa searches.
  Initial still-unfilled targets include `0520233`, `0520632`, `0520633`,
  `0521133`, `0534631`, `0534832`, `0534834`, `0534932`, `0536631` and
  `0536831`. No Akita placement or provenance update was saved in this pass;
  earlier Ogata/Daisen searches below remain completed, not new leads.
- `2420232` (Yokkaichi Kusumachi Kita Gomeizuka): the official
  [fiscal 2022 building-maintenance report](https://www.city.yokkaichi.lg.jp/www/contents/1001000001638/simple/R4nendo.pdf),
  PDF page 16, has a site-plan intensity-meter label near Kusu Civic Center and
  Kusu North Kindergarten. Visual inspection found the meter label on the
  preconstruction plan, but did not establish the completed site's host boundary
  or a verified current Civic Center placement. The center's published address
  alone does not establish placement.
- `2120932` (Hashima): an official 2024 meter-relocation notice must be followed
  through to its completed destination before assigning the former or current
  City Hall address. A historical installation case study is not continuity
  evidence by itself.
- Nakagawa's separate Ogawa station and Nakatsugawa's Kashimo station retain
  relocation leads without verified completed destinations. No placement
  promotion has been made for these leads; Yamagata's cable-TV placement is now
  completed above.
- `0920133` (Utsunomiya Nakaokamoto): the official
  [2025 disaster-plan appendix](https://www.city.utsunomiya.lg.jp/_res/projects/default_project/_page_/001/003/239/r7.3_siryohen.pdf)
  links the 2015 move of the Shirasawa meter to the Kawachi centre relocation.
  The current centre guide publishes `宇都宮市中岡本町3221番地4`, but stronger
  direct destination/host evidence is still needed; the shared locality alone
  is insufficient. No placement promotion has been made.
  Sakai's original 2011 survey page `http://sakaiy.main.jp/113/008.htm` was
  fully text-read and identifies the former Shirasawa/Kawachi center host;
  it predates the 2015 move and does not establish the current destination.
- Recover the former official Mito station/facility table at
  `https://www.jma-net.go.jp/mito/eq/seismograph_list.html`, if possible.
  The current endpoint and the web-tool archive request did not yield the
  table. A third-party reference is only a discovery lead, not placement
  evidence. The current Mito station map does not replace the missing table.
- Focused Gunma searches and the prefectural network diagram yielded locality
  or generic network information only for the other candidates checked. Do not
  promote those records without direct instrument-to-host evidence.
  The March 2026 prefectural appendix (1,012 pages) was fully text-searched,
  including broader observation terms and its contents, without an individual
  meter-host inventory. Further complete extracted-text searches found no
  additional hosts in Ota's 128-page appendix, Numata's 85/93-page volumes,
  Isesaki's March 2025 plan (380 pages), Takasaki's March 2026 earthquake/appendix
  volumes (103/146 pages), Shibukawa's May 2026 volumes (200/124 pages),
  Tatebayashi's earthquake/appendix volumes (224/48 pages), Meiwa's March 2025
  appendix (99 pages), Chiyoda's March 2023 appendix (59 pages), or Oura's
  340-page draft-like plan (blank adoption date on its cover). These are text
  searches, not visual inspection of every page; do not redownload them as new
  leads or infer branch-office hosts from generic network diagrams.
- Okinawa's [September 2026 upgrade specification](https://www.pref.okinawa.lg.jp/_res/projects/default_project/_page_/001/041/409/03shiyousyo.pdf)
  covers server work and network totals. Table 10-1 also identifies selected
  meter sites, including the five placements in the latest checkpoint.
  The [Q&A appendix](https://www.pref.okinawa.lg.jp/_res/projects/default_project/_page_/001/041/409/06shitumonkaitour8dshindo.pdf)
  has image-only diagrams on PDF pages 3–7; all five have now been visually
  inspected and show server-room/rack information, not station-host addresses.
  The [fiscal 2026 maintenance tender](https://www.pref.okinawa.lg.jp/shigoto/nyusatsukeiyaku/1015342/1025066/1037591/1039485.html)
  advertised two source ZIP bundles, but both downloads returned 404 during
  research. A public tender-index preview lists `07_bessi1_kasyoitiran_R8dshindo.pdf`
  as a possible site inventory; recover an official copy before using it.
  No placement was promoted from network totals or the third-party preview.
- Gifu's [7 February 2025 procurement notice](https://www.kouhou.pref.gifu.lg.jp/gougai/pdf/25020703.pdf)
  identifies the April 2025–March 2030 intensity-network maintenance contract
  and directs readers to the prefecture's electronic procurement information
  system for its documents. Locate the official specification for tender
  `21111111520250001`; its public preview mentions a maintenance-target section,
  but no official station inventory has yet been inspected. No placement was
  promoted from the notice or a generic claim about meters at municipal halls.
  The official [bid index](https://www.pref.gifu.lg.jp/bid/search/bid_static_html_2.html)
  links the [public procurement information system](https://www.e-chotatsu.dentyo.pref.gifu.lg.jp/ppij/PpiJGyomuStart.do?kinouid=GP5000_Top&dantaiCd=21).
  The [official system specification](https://www.pref.gifu.lg.jp/uploaded/attachment/480178.pdf),
  PDF pages 4–5 / printed 2–3, explicitly distinguishes login-free bid-information
  viewing from authenticated bidding and gives public-information hours of
  **weekdays 06:00–23:00 JST**. The portal/e-portal timed out on Saturday
  17 October 2026, outside those published hours; this is not evidence of a
  registration requirement or permanent outage. Resume through the normal
  official route on an operating weekday, without an account or bypass.
  No official station inventory has been recovered; this remains an open lead.
  The complete four-page gazette was subsequently read. The separate public
  [CALS archive](https://www2.cals.pref.gifu.jp/qualified/ppi.html) was searched
  with its correct Shift_JIS encoding: its two intensity-related rows concern
  2024 server work at the prefecture/disaster-exchange centre, not meter hosts.
  The third-party listing previously returned 403 and the latest public request
  reached a viewing quota/registration offer; research stopped at that gate.
  Its search preview is not an inspected installation schedule. Hashima
  `2120932`: the [27 March 2024 restoration notice](https://www.city.hashima.lg.jp/5434.html),
  also linked from the [crisis-management index](https://www.city.hashima.lg.jp/1088.html),
  was fully read and confirms the City Hall meter was unavailable from 7 March
  for relocation and restored on 27 March, without
  identifying the destination. Panasonic's public City Hall installation case
  does not establish a post-move date; neither source supports assigning the
  current hall parcel yet.
- Yamanashi source-recovery qualification, correcting the preceding no-hit
  inference: `https://www.pref.yamanashi.jp/shobo/documents/88770017458.pdf`
  still returns 404 directly, and the cached 25-page chapter omits most diagram
  text. Subsequent search-index results expose its printed page 40 / PDF page
  24, 山梨県震度情報ネットワークシステム回線構成図, including Hokuto branch
  hosts (明野, 高根, 長坂, 大泉, 白州, 武川 and 小淵沢), Kai Futaba and southern
  branch offices. The earlier cached-text no-hits therefore do **not** establish
  a wrong source. This is an older diagram, with historical municipality names;
  full visual recovery and current host/relocation corroboration remain pending.
  Do not silently recertify the earlier Hokuto, Kai and southern Yamanashi
  assignments or reuse the diagram without checking continuity. No station
  field or coverage count changed from this discovery.
  The March 2025 prefectural plan (419 pages) was fully text-searched; its
  network description at PDF page 69 is generic, not a named host inventory.
  The March 2026 main/appendix contents were checked, but the full volumes
  remain unsearched. Hokuto's 2014 evaluation preview describes moves with
  branch offices, but the full document could not be retrieved. Kofu's 2008
  Kamikuishiki relocation tender is a lead, not verified present placement;
  the current Yamanakako plan likewise remains unread after failed retrieval.
  After Oshino's saved addition, seven Yamanashi gaps remain: `1920133`,
  `1920134`, `1921137`, `1936431`, `1942232`, `1942531` and `1943034`.
  Doshi's 2012 plan preview predates the now-verified JMA relocation above;
  the full older plan and the indexed March 2021 revision timed out. Seek an
  explicit destination or current installation source, not the old hall address.
- Latest unfinished Chiba search: Kashiwa `1221733` (`柏市大島田`, approved
  Oshimata) remains locality-only. The [15 July 2014 municipal newsletter](https://www.city.kashiwa.lg.jp/policy_pr/pr/e-book/h260715/HTML/index4.html),
  complete HTML page 4, advertises a children's visit to see a 地震計 at
  沼南庁舎 and a separate rain gauge at the fire station. This establishes a
  historical generic seismometer reference, not yet identity/continuity of the
  reporting intensity meter. The facility guide's published Oshimata 48-1
  address is not grounds for an assignment by itself. The [current plan index](https://www.city.kashiwa.lg.jp/kiki/anshinanzen/disaster/bosaikeikaku/bosaikekaku.html),
  updated 2 April 2026, identifies the adopted March 2025 revision. Its
  [353-page main plan](https://www.city.kashiwa.lg.jp/documents/45/03.pdf) and
  [204-page appendix](https://www.city.kashiwa.lg.jp/documents/45/02.pdf) were
  subsequently fully text-searched for 震度計, 地震計, 感震器 and 強震, with
  no hits. Main-plan PDF pages 54–55 and 109–111 were fully text-read and give
  generic communications information, not a host. This is not complete visual
  inspection of every page. Seek a different direct installation/continuity
  source rather than repeating this text search. Do not substitute a later
  revision proposal for the adopted plan.
  No Kashiwa JSON field was changed. Noda Higashihoshubana searches supplied
  hazard maps, not host evidence. JMA's [11 May 2023 Kisarazu field report](https://www.data.jma.go.jp/choshi/shosai/info/20230511_houdou4.pdf)
  was fully text-read: it discusses the Fujimi meter and nearby damage but
  names no facility/address. No placement was assigned to either station.
- Latest Nagahama check: the [current plan index](https://www.city.nagahama.lg.jp/0000001062.html),
  updated 14 April 2026, links replacement main/appendix PDFs, not the old
  `honpen.pdf`. The large main PDF could not be read (web size limit/direct
  403); the 222-page appendix gave no meter hits in cached-text searches,
  which is not a complete visual inspection. Ritto's March 2025 appendix,
  printed 資185 / PDF page 193, names only Ritto City Hall, not Nagahama.
  Do not assign Nagahama's current main-hall address from proximity.
- Further Fukuoka/Oita and historical-source checks yielded no additional
  promotion beyond Ogori. JMA technical report 135, Chapter 2 (99 pages), was
  fully text-searched; the first nine pages were read. Explicit southern hosts
  encountered were already addressed; later image-only tables were not fully
  visually inspected. Yuki Sakai's [original 2005 survey](http://sakaiy.main.jp/fos.htm)
  and its Miyaki Kitashigeyasu detail were text-read in their original encoding.
  The latter places the meter at the old hall, but an indexed 2017 municipal
  facility plan describes subsequent rebuilding/partial demolition. The full
  rebuilding PDF remains unread and instrument continuity is unproved: do not
  promote `4134636` from the old hall statement or today's office address.
- Miyazaki follow-up: Ebino's April 2025 earthquake parts (23/21 pages) and
  communications appendix (3 pages) yielded no meter-host hits in web text
  searches. The [official plan index](https://www.city.ebino.lg.jp/gyosei_shisei/keikaku_seisaku/2087.html),
  updated 23 October 2025, and the four-page [appendix contents](https://www.city.ebino.lg.jp/material/files/group/5/007.pdf)
  have now been read. The 61-page [laws/rules appendix](https://www.city.ebino.lg.jp/material/files/group/5/008.pdf)
  and eight-page [transport/public-facilities appendix](https://www.city.ebino.lg.jp/material/files/group/5/014.pdf)
  were opened only at initial excerpts, not fully searched or inspected. The
  [agreements appendix](https://www.city.ebino.lg.jp/material/files/group/5/009.pdf)
  exceeded the web reader's size limit (about 16.5 MB) and remains uninspected;
  try direct public download and text search before examining matching complete
  pages. This read-only continuation produced no saved placement or provenance.
  Do not assign K-NET MYZ009's City Hall host/address to the municipal Ebino
  station `4520930`; the historical municipal-network table has no Ebino row.
  Misato's March 2023 plan (504 pages) has a generic network diagram at PDF
  page 46; only the first matching web-text context was inspected, not every
  possible occurrence. The prefecture's current index identifies the adopted
  March 2026 plan, but its large earthquake PDF remains uninspected. These
  checks produced no promotion. Bunkyo's Civic Center meter reference concerns
  Kasuga, not the unfilled Hongo station; do not transfer that host to Hongo.
- Saga's fiscal 2026 network-maintenance appendix supplied aggregate information
  and blank report forms rather than station hosts. Other linked specification
  and diagram downloads returned 404. The latest Fukuoka/Tagawa appendix check
  likewise supplied locality information without direct host evidence. None of
  these checks produced a placement promotion.
- The latest focused Fukuoka searches and Saiki, Yufu, Bungo-Ono, Usuki, and
  Nakatsu plan checks did not supply additional direct host evidence. Leave
  their unverified records unchanged rather than assigning ordinary office
  addresses from locality matches or generic network descriptions.
- Setagaya `1311231`: Meisei Topics VOL.52 (26 August 2010), fully text-read,
  explicitly captions the ward-hall intensity-meter system. Confirm instrument
  continuity through the phased hall reconstruction before assigning a current
  wing or replacement building. This report does not identify the three other
  Setagaya fire-service hosts; no promotion was made.
- Ota `1311130`: Meisei Topics VOL.61 (26 May 2011) confirms system supply but
  does not explicitly name its placement facility. The official fiscal 2022
  contract-list lead `0501soukatuhyou.pdf`, row 27, identifies an instrument
  renewal contract (10 January 2023), not its host; the complete document and
  individual specification still need inspection. Do not infer the main hall.
  Meisei Topics VOL.33 (29 January 2009), for Bunkyo, has now been fully
  text-read and visually inspected: an unnamed suitable meter site transmits
  to Civic Center. It does not establish Civic Center as the meter host;
  the earlier basement-instrument reference may concern a different instrument.
- Nakano's new-hall meter procurement and relocation expenditure do not yet
  identify the remaining Egota/Chuo reporting hosts. Itabashi's official page
  names a Takashimadaira meter but not its facility. No promotion was made.
- Shiraoka `1124630`: the official 31 July 2026 restoration notice was fully
  read. It confirms service restoration after the May 2025 City Hall fire but
  does not identify the reinstated meter's host; do not assign the main hall
  or temporary offices from that event or the department contact address.
- Hyogo's recovered February 2026 inventory `yobou4-1.pdf` supplies localities
  and providers, not facility hosts. Tamba's fiscal 2025 Tanigawa reinstall
  contract lead likewise lacks a named host. Samukawa citizen comments about
  hearing a broadcast near Town Hall are not an official instrument-host
  statement. Recent Okinawa municipal-plan checks supplied no additional
  direct hosts; the Daito JMA observation page concerned already-addressed
  stations. None of these checks produced a promotion.
- Akita follow-up produced no additional hosts. Ogata's March 2021 prevention,
  earthquake and appendix volumes were searched; earthquake PDF page 29 /
  printed page 765 says real-time intensity can be checked at Village Hall,
  not that the meter is installed there. Recover links from
  `https://www.vill.ogata.akita.jp/archive/contents-10`. Daisen's November 2025
  earthquake and appendix volumes were fully text-searched with whitespace
  normalization and yielded no intensity-meter host statement; their current
  index is `https://www.city.daisen.lg.jp/archive/contents-9695`. Mitane and
  Ikawa search previews supplied only localities or generic maintenance;
  those previews were not full document inspections. Katagami's 2011 council
  question naming Tenno Hall predates its 2015 move and is not an administrative
  placement answer. Oga's prefectural inventory supplies localities/providers,
  not hosts. Akita JMA's July 2026 monthly report was fully checked without a
  host statement; the other linked monthly reports were not bulk-read.
- Date `0721336` (Maekawara): the official fiscal 2024 relocation contract
  `https://www.city.fukushima-date.lg.jp/uploaded/attachment/66085.pdf`
  identifies work in Maekawara but does not establish its completed destination.
  The new Date General Branch opened on 23 March 2026 at Maekawara 25 after
  temporary use of Date Welfare Center. Do not infer that the 2024 meter move
  went to the new hall. The other unfilled Yanagawa, Hobara and Tsukidate hosts
  need individual evidence; Ryozen `0721337` is already addressed from JMA's
  March 2026 notice. Search previews of the new-hall material are discovery
  leads, not completed source inspections.
- Sukagawa `0720737` (Hachimancho): Sakai's original 2011 survey page
  `http://sakaiy.main.jp/113/015.htm` was fully text-read and explicitly
  identifies the former City Hall host. That hall was destroyed in 2011 and
  rebuilt in 2017; establish meter continuity before assigning the new hall,
  even if its address matches. The survey parent is
  `http://sakaiy.main.jp/113d.htm`; the original pages can be read over HTTP
  with Japanese cp932 encoding when HTTPS web retrieval fails.
- The recovered 2021 Fukushima field-survey paper
  `https://www.jstage.jst.go.jp/article/jaee/24/1/24_1_148/_article/-char/ja/`
  (published February 2024) was fully downloaded and text-searched. Its 11
  stations already have addresses; it supplied no additional promotions. The
  2022 survey index at `http://nakazawa.main.jp/eq/2022fks.html` was fully
  text-read; apart from the now-completed Kashima record, its sites are already
  addressed. The former Kyoto repository PDF link for `ndrc_59.pdf` now returns
  an HTML application rather than a PDF, and `shiomitsu.site` returns empty
  HTML; do not repeat those failed downloads as if they were source inspections.

### Earlier placement research

The earlier locality-only refinement preserved the then-current coverage counts while making
the fallback data more useful: 944 catalogue-only records now retain their
official JMA observation-point label as `placementLocalityJa`, rather than a
coarser municipality or ward label. This is locality evidence only: none was
promoted to a facility or an exact address, and the JMA list recheck found no
additional exact name-to-address match. The three facility-only records remain
explicitly distinct from the 806 records still needing facility/address
research.

The latest Yamanashi Prefecture pass promoted 13 stations to exact addresses.
Its official earthquake-network documentation names the host offices, while
Hokuto City, Kai City, Ichikawamisato Town, Minobu Town, and Nanbu Town publish
their full Japanese addresses. The additions cover seven Hokuto general
branches, Kai City's Futaba and Shikishima offices, Ichikawamisato's Mitama
Branch, Minobu's Shimobe Branch, and Nanbu Town's main and Nanbu branch offices.
No placement was inferred from a coordinate, office proximity, or a matching
locality name alone.

The latest completed official-source batches converted confirmed facility-only
records to exact published addresses: one in Okinawa (`4735831`, Kita Daito
Village Hall), 21 in Toyama, 74 in Nagano, 69 in Osaka, one in Saga, and 22 in
Kyoto. An official Noshiro City construction record also directly placed
`0520232` at Noshiro City Hall and supplied its address. Nagano's records
cover municipal halls, branch offices, fire stations, public facilities, and
parks whose host identities come from Nagano Prefecture's official seismic-network
table and whose exact addresses come from the relevant municipal, fire-authority,
or other official facility publication. Osaka's completed records cover Osaka
City and Sakai fire services plus municipal and town offices, using Osaka
Prefecture's official seismic-network table and each host authority's address
publication. `2021532` (former Narakawa Branch Office) was subsequently
promoted when Shiojiri City's historical-site page published the former branch
address, `長野県塩尻市木曽平沢2221番地`. `2040733` (Achi Seinaiji) was subsequently
promoted when JMA's July 2023 current row directly identified its new host and
address. Fukui Prefecture's official seismic-meter location dataset subsequently
directly identified the facilities and published addresses for 21 further
records. `2520431` (Ōmihachiman Azuchi Shimo Toyoura) was subsequently promoted
to Azuchi Community Center, `滋賀県近江八幡市安土町下豊浦4660番地`, using the city’s
current disaster-plan placement table and official facility address. `3321538`
(`美作市美来`) remains deliberately unmapped: available evidence
does not directly map the reporting station to a candidate facility.

The newest bounded batch added 39 exact Nara Prefecture seismic-network
placements. Ikoma City's current official disaster-plan appendix directly pairs
each affected observation label with its host facility and published Japanese
address, including Nara City Hall, Uda's four regional offices, and municipal
or village offices across the prefecture. `2920734` (Gojō Okaguchi) remains
locality-only: the available material does not identify its host facility or
street address.

Subsequent focused official records added three Fukushima municipality sites,
two Kiryu branch offices, two Asahi branch facilities, the Mabashi Fire Station
in Matsudo, Isumi City Hall's Misaki Office, Iga's Abo District Civic Center,
and Kitaakita's Moriyoshi and Aikawa branch offices. Each address was retained
only where the official evidence directly identified the station host and the
published facility address.
Evidence URLs and the full research provenance remain outside the compact runtime
projection.

The current official-source passes added direct, published placement/address
evidence in Akita for `0521130` (Katagami City Hall Showa Branch), `0521131`
(Katagami City Hall Iitagawa Branch), four Yuzawa City offices, `0520340`
(Yokote Jūmonji Office), `0536332` (Hachirogata Town Hall), `0534835` (Mitane
Yamamoto Branch), and `0521238` (Daisen City Hall Omagari Office); in Fukushima
for four Nihonmatsu City offices (`0721030`, `0721031`, `0721032`, and
`0721034`); and in Saga for `4120137` (Saga City Hall Yamato Branch) and
`4120838` (Ogi City Hall Mikatsuki Office). The Oga municipal plan only supports
the localities for `0520632` and `0520633`, and Mitane's current plan does not
directly identify the two remaining host facilities; neither case was promoted
to a facility or exact address.

Subsequent JSON-only official-source batches added one Kumamoto municipal
placement, six Fukuoka City fire-station placements, and municipality/fire
authority placements in Nogata, Umi, Shingu, Kasuya, and Yoshitomi. An official
Hokkaido Kamikawa installation table also confirmed the host facilities for
stations in Takasu, Higashikagura, Toma, Pippu, Higashikawa, Kenbuchi, Nayoro,
Wassamu, Otoineppu, Nakagawa, and two public-site placements. Exact addresses
were recorded only where the matching host authority published them; the
remaining table evidence is retained as facility-only or source provenance.

The subsequent direct municipal passes added four exact Ibaraki placements
(two Mito facilities, Hitachi Jūō Branch, and Kitaibaraki City Hall), 46
Shimane prefectural network placements from its official station/facility
list, four Kazo City instruments at City Hall and the three general branch
offices, and two Gyoda City instruments at City Hall and Minamikawara Branch.
The Shimane, Kazo, and Gyoda records carry both the official placement evidence
and the facility/address source URLs; non-matching labels remain locality-only.

The latest bounded batch added 34 exact placements from Tottori Prefecture's
2023 official seismic-observation list. That direct station-label/facility/
address table covered Tottori City general branches, municipal and town halls,
branch offices, public facilities, and the remaining local-government sites in
the published list. Each record retains the prefectural list URL, has
`exact_address` precision, and was promoted only because the source explicitly
pairs the station with its host facility and Japanese address.

The next direct municipal-evidence pass added seven exact placements: Zushi
Fire Headquarters, Yamato City Hall, Minamiashigara City Hall, Nakai Town Hall,
Matsuda Town Hall, Isehara Fire Station, and Mizunami City Hall. Each promotion
uses a host authority's explicit seismic-instrument placement statement paired
with that authority's published facility address; no placement was inferred
from coordinates or locality names.

The latest Shiga pass added 27 exact placements. A Shiga Prefecture seismic
station/host-facility table was matched only where its station label exactly
matches the current JMA Hikone station list; each resulting municipal hall,
branch office, fire-station, or public-facility identity was then paired with a
published address from the responsible municipality. The additions cover
Nagahama, Takashima, Toyosato, Taga, Hikone, Kora, Hino, Ryuo, Aisho, Yasu,
Kusatsu, and Higashiomi. Former or discontinued host facilities remain
unpromoted when continuity between the historical table and a current site is
not directly supported.

The subsequent Hyogo pass added five exact placements using direct municipal
installation statements, supported where needed by current JMA regional station
lists and the host authority's own address publication: Kawanishi City Hall,
Takarazuka City Hall, Kurokko Plaza in Nishiwaki, Seido Elementary School in
Ashiya, and Nishinomiya North Fire Station. Each record retains the direct
official evidence URLs. No facility was inferred from a locality, coordinate,
or nearby site.

The next bounded municipal-evidence pass added five exact placements without
touching the workbook: Kawamata Town Hall in Fukushima, and Isumi City Hall
Ohara Office, Mobara City Hall, Funabashi City Hall, and Abiko City Hall in
Chiba. Each source directly identifies the seismic instrument at the named
host site and the host authority publishes the recorded Japanese address. The
former Isumi Misaki office was deliberately left locality-only because the
current official page does not establish continuity with the historical meter
location.

The most recent Chiba pass added 39 exact municipal-hall and town-hall
placements. Chiba's official disaster plan states that the prefectural
municipal intensity instruments are installed at each municipality's main
office building or grounds. Records were promoted only when the current
station's Japanese locality exactly matched that main-office locality and the
responsible municipality published the facility's full Japanese address. This
adds, among others, city halls in Nagareyama, Ichihara, Sosa, Togane, Ichikawa,
Narashino, Kashiwa, Matsudo, Tateyama, Kimitsu, Inzai, and Minamiboso, plus
municipal and town halls in Chonan, Kozaki, Otaki, Onjuku, and Kyonan. Branch,
secondary, relocated, and merely nearby sites remain locality-only unless a
direct source identifies them.

The subsequent official-source pass added two further Chiba main-office
placements under the same rule: Noda City Hall (`1220832`) and Shisui Town Hall
(`1232231`). Direct ward publications then established the measurement meters
at Shinagawa City Office (`1310931`) and Koto City Office (`1310831`), with the
ward-published addresses recorded. Ota's official system publication supports
only the more precise Kamata locality for `1311130`; it deliberately remains
locality-only because it does not identify a host facility or street address.

The latest direct Tokyo municipal pass added seven exact placements: Hino
Disaster Information Center, Musashimurayama First Elementary School, Hamura
City Hall, Higashikurume City Hall, Ogikubo Fire Station, Suginami Fire
Station's Takaido Branch, and Adachi City Office. Each addition pairs an
official seismic-meter placement statement with the host authority's published
Japanese address; no site was inferred from coordinates or the station locality.

The subsequent bounded official-source pass added four further Tokyo municipal
placements (Komae, Kodaira, Musashino, and Mizuho) and two Toshima Village
branch offices (Hirashima and Takarajima). Further remote-island research added
exact Mishima Village facilities, Toshima Village Akusekijima Branch Office,
and Setouchi Ikejichi Assembly Hall. A current JMA March 2026 station-code
notice then directly established the Suwanosejima and Kodakarajima branch-office
placements, superseding prior prefectural Community Hall labels.

JMA's November 2025 and March 2026 current station-code notices supplied
direct placement/address rows for further stations and corrected records where
the newer source documents a move. The November notice, for example, added
direct municipal placements in Chikujo, Isumi, Nagahama, Maibara, Moriyama,
Yasu, Koka, and Higashiomi, and corrected moves in Yomogita, Miura, Gujo,
Yatsushiro, and Kakeroma. Kakeroma's former Seso Port facility label was
removed: the current notice supplies its new exact address but does not name a
replacement host facility, so none was invented.

JMA's March 2025 current station-code notice added four further exact
facility/address placements: Nakajima Village Hall, Inzai City Inba Branch,
Shimokitayama Village Hall, and Kurate Town Hall. It also documents moves for
Akashi Futami and Minamisatsuma Bonotsucho Kushi. The new Akashi row supplies
an exact address but no host facility, so the former Nakazaki Park label was
removed; Kushi is directly identified at Kushi Branch Office.

A retrospective pass through JMA's July 2023 current station-code notice added
31 exact placements. Its current rows directly identify the host and address
for local-government stations in Ibaraki, Saitama, Tokyo, Kanagawa, Fukui,
Yamanashi, Nagano, Nara, Shimane, Saga, and Oita. The evidence also supersedes
the former Seinaiji Promotion Office label for `2040733`: the current row
places it at Achi Village Seinaiji Promotion Office, `762-1 Seinaiji`, with a
published address. No old-side address was used.

Ena City's current disaster plan directly maps six local-government station
labels to their host facilities. The city's own facility pages supply the
published addresses for Iwamura, Akechi, Yamaoka, and Kushihara Promotion
Offices, Ena City Hall, and Kamiyahagi Elementary School. All six were promoted
to exact addresses; no station location was inferred from the address alone.

Hiroshima Prefecture's August 2026 seismic-network upgrade specification
directly lists 66 work sites with their host facilities and published Japanese
addresses. The confirmed records span Hiroshima's wards and the cities and
towns of Miyoshi, Shobara, Akitakata, Akiota, Mihara, Onomichi, Fukuyama,
Kure, Otake, Etajima, Fuchu, Sera, Jinseki Kogen, Fuchu Town, and
Osakikamijima. Each was promoted only where the station locality matched the
listed network work site; no facility or address was inferred from coordinates.

Three direct Fukushima field-survey and municipal-source records placed the
Soma, Kunimi, and Shinchi stations at their respective city or town halls.
Kiryu City's own seismic-instrument page then directly identified the
Kurohone and Niisato stations as being on the grounds of their branch offices;
the city profile page supplied their published Japanese addresses. These five
records were promoted to exact addresses without relying on locality or
coordinate inference.

The current JMA-list recheck found no exact name-to-address match among the
remaining locality-only records, so it produced no placement promotions.
Coordinate-adjacent candidates were explicitly rejected as insufficient
evidence. JMA's February 2024 observation report did refine `2120342`
(Takayama Takane) to the official locality `高根町上ケ洞`; it identifies neither
a host facility nor a street address, so the record remains at
municipality-or-ward precision and the coverage counts are unchanged.

The latest direct municipal records added nine exact placements. Fukaya City's
official emergency-response plan explicitly accounts for its four meters at
City Hall and the Hanazono, Okabe, and Kawamoto general branch offices; the
current station labels map one-to-one to those four hosts. The city publishes
each office's Japanese address, so `1121834` through `1121837` were promoted
to exact addresses. Kiyose's relocation report directly places `1322141` at
the rebuilt Kiyose City Hall, whose facility page publishes its address.
Kunitachi's and Tachikawa's official disaster plans directly place `1321530`
and `1320231`, respectively, on their city-hall grounds; each city publishes
the corresponding Japanese address. Hinode Town's official 2022
instrument-replacement record directly identifies `1330540` as installed at
Hinode Town Hall and supplies its Japanese address. The separate `1322152`
record remains locality-only: no source identifies its host facility or exact
address. Machida City's official newsletter directly identifies the meter at
City Hall, allowing `1320932` (Machida Morino) to be placed at Machida City Hall
with its published Japanese address; `1320952` (Machida Honmachida) remains
locality-only because that evidence does not identify its host facility.

The current JSON-only continuation added exact placements at Matsusaka City
Hall, Meiwa Town Hall, Okutama Town Hall, Kadogawa Town Hall, Omachi Town Hall,
Kamimine Town Hall, Kouhoku Town Hall, Kiyama Town Hall, Hanyu City Hall, Shiki
City Hall, Hasuda City Hall, and Kanra Town Hall. Each promotion was made only
after a direct official station-to-facility statement and a separate official
publication of that facility's Japanese address. In particular, Kanra Town's
current disaster plan explicitly identifies the `甘楽町小幡` meter as being at
Kanra Town Hall; the town's facility page publishes
`群馬県甘楽郡甘楽町大字小幡161-1`. Focused Fukushima, Gunma, Kyoto, Saga,
Miyazaki, and Okinawa searches that named only a locality or a municipality's
network participation made no promotion.

The latest Miyazaki official-source pass added 11 exact placements: Kijo Town
Hall, Nishimera Village Office, Morotsuka Village Office, Shiiba Village Office,
Nobeoka City Hall's Kitaura General Branch and main office, Misato Town Hall,
Kawaminami Town Hall, Gokase Town Hall, and Miyazaki City's Takaoka and
Sadowara General Branches. The NIED Miyazaki seismic-network catalogue directly
ties each station to its host parcel; the relevant current municipality confirms
the host's present address. Two tempting candidates were deliberately not
promoted: the former Togo Town Hall site no longer hosts the relocated branch,
and the former Takanabe Town Hall parcel differs from its current office.

## Do not redo or change

- Do not rebuild the audit from scratch. For the current placement-research
  phase, use only `station_metadata_sources.json`; do not read, edit, regenerate,
  or synchronize the workbook unless the user explicitly requests it.
- Do not re-research, replace, or return the 13 approved municipality-singleton
  mappings to `Needs Research` unless the user explicitly changes the decision
  or the bundled catalogue later gains another station in that municipality.
- Do not replace the two approved Sapporo facility labels with neighbourhood
  names unless the user explicitly changes the decision.
- Do not replace the two approved Kutchan labels with neighbourhood names unless
  the user explicitly changes the decision. Preserve the verified `0140020`
  parcel address and museum-grounds location note.
- Do not infer exact addresses from catalogue or provider coordinates. Record a
  street address only when a source actually publishes it, with its evidence URL.
- Do not invent transliterations, silently relabel Google values as official, or
  force uncertain matches.
- Do not alter Japanese names, parser/report merging, station coordinates, or
  provider architecture for this workstream.
- Do not make a report-only or map-only naming workaround; the eventual behavior
  belongs in the shared naming path.
- Do not commit `tools/source/mt_town_all.csv`; it is a large local reference and
  is ignored by `.gitignore`.
- Do not re-bundle the preserved baseline map in the APK. It is retained at
  `outputs/station-name-audit/station_english_names_baseline.json` as the exact
  pre-implementation snapshot. The active APK resource is
  `app/src/main/res/raw/station_english_names.json`.
- Preserve unrelated local edits. These notes describe shared task state and do
  not claim exclusive ownership of any file.

## Exact next steps

- Seek installation or maintenance records tying Sakai Asahimachi
  `0854631` to a numbered lot, and comparable records identifying the current
  installations for Awaji Iwaya `2822634`, Namegata Aso `0823333`, Kyotamba
  Komo `2640733`, and Fukuchi Benjo `4061033`. Retain the saved source notes
  on the former facilities and proposed locations when checking new evidence.
- Verify the receiving sites for Ureshino `4120934`, Mitagawa `4132734`,
  Higashisefuri `4132735`, Chiran `4622333`, and Ochi `4120244` using
  installation or handover records. For the archived Higashisefuri `4132733`
  and Ochi `4120243` records, seek the individual lots within the documented
  former civic grounds.
  [JMA station change notice](https://xml.kishou.go.jp/20261019_jmaxml_info.pdf#page=3) · [JMA bulletin before the switch](https://www.jma.go.jp/bosai/quake/data/20261119022646_20261119022225_VXSE5k_1.json)
- Setagaya and Arakawa's November SK-net references are saved in the JSON.
- Miwa `0822535` has a published two-lot facility address. Keep the individual
  meter lot open pending an installation record. Seek a completed installation
  record for the western approach at Naganohara `1042431`.
- For Yufu Yufuin Kawakami `4421336`, seek a completed relocation record or
  site plan that identifies the meter parcel. Shimotsuma Kinu `0821034` now
  has a published facility address, with the precise mounting point open.
- Seek installation records for the exact street address of Sayo Town Hall
  and Health Center `2850130` and the Nango Branch Office frontage `4543130`.
  Shimojishima Airport `4721439` now has a published facility address.
  Seek the receiving-site record for Hyuga Togo Yamage `4520632`.
- Himeji Shirahama `2820145` now has the fire branch's published grounds
  address. The precise mounting point remains open.
  [Himeji fire branch](https://www.city.himeji.lg.jp/anzen/0000007118.html)
- Ogaki Marunouchi `2120234` still needs a meter installation plan. Current
  observation maps center just south of City Hall across the street. The spring
  2021 station activation coincides with work on the City Hall grounds.
  Chikugo Yamanoi `4021130` remains at locality precision. The city says its
  public listing stops at Yamanoi to prevent tampering.
  [Ogaki observation map](https://www.j-risq.bosai.go.jp/report/mun/21383/R/20261108010451/0089/00001/R-20261108010451-0089-00001-GSI_OBS.png) · [Ogaki City Hall project](https://www.city.ogaki.lg.jp/0000053160.html) · [Chikugo City response](https://www.city.chikugo.lg.jp/shisei/_5644/_7347/_31889.html?media=pc)

1. Seek the prefecture’s site schedule or design specifications for Fukushima’s
   2024 seismic-intensity network renewal tender `24-05010-0002`. Check whether
   it names the physical meter installations. Date Maekawara `0721336` now has
   a published host address. For Ōkawa Sakemi `4021230`, seek a prefectural site inventory or
   the 2025 maintenance specifications. Tsuchiura Tanaka `0820332` now has a saved address
   at the fire department headquarters and fire station grounds. Follow Hashima
   `2120932`'s actual completed meter-move destination, not its
   current City Hall footer or undated Panasonic case. Resume Gifu's official
   login-free procurement route during published weekday hours for tender
   `21111111520250001`'s individual site inventory; do not retry the third-party
   registration gate. Kanuma `0920532` and the Ohtawara stations Yuzukami
   `0921034` and Honcho `0921033` have saved host-site addresses. Ohtawara's
   annual-report and current-plan text checks are completed; do not repeat
   them as uninspected leads. Fujisato's recovered R7 plan searches are saved
   provenance, with volume ③ still unsearched; prefer an individual installation
   inventory or site contract rather than repeating the five completed volumes.
   The former Sakaemachi host remains in Mimasaka's provenance. Its current
   City Hall and Disaster Prevention Park grounds are saved. Toshima's adopted-plan
   text searches and Sano's locality-only FAQ are completed. Final host-site
   addresses for Toshima Minami-Ikebukuro `1311631` and Akabane `1311753`
   are saved, as is Senju's. Alternatively, inspect
   Ebino's mostly scanned agreement pages or follow the three
   saved Miyazaki historical-host/current-address gaps above. Ebino's laws/rules
   and transport/public-facility appendix text searches are completed, not pending.
   Establish the
   reporting meter's current host or retention/transfer, not just today's office
   address. Alternatively, follow Munakata's old/new comparison or Oita's
   current-host continuity gap. Miyama, Hommachi and Kawasato are now
   saved and must not be treated as an outstanding address gap. First check
   the relevant JSON records before researching already-addressed stations.
   Inspect complete installation statements and independent current facility
   addresses before saving. The Ōmiya Daimon elementary school placement is
   saved. Tokigawa's direct main-building guide is
   recovered and its address saved. All listed Saitama and Tokyo placement
   scripts are already applied: do not rerun them. Continue the remaining public Tokyo inventory rows with
   independently verified addresses and relocation continuity. Alternatively,
   seek a direct Fukushima municipal installation or relocation inventory rather than
   repeating the completed Tamura/Motomiya/Otama/Samegawa plan text searches.
   Noshiro's and Yokote's selected Akita plan/appendix text searches are also
   completed without another host. The Saga annual report, Kasuga volumes, selected Sumida information volumes and
   Izumizaki text searches are completed; Chuo's misencoded main-plan search
   remains qualified; alternate revision/appendix text searches are now completed
   without direct host proof. Akita's
   2017 network-update site inventory remains a lead, but Kosaka's current
   plan link is recovered and Ikawa/Mitane text searches are completed.
   Mie's placement-address queue is complete. Recheck the relevant JSON rows
   before pursuing earlier Kanagawa and Saga leads. The current Miyaki
   Kitashigeyasu host `4134636` and its address are saved.
   Continue JSON-only research. The listed Hida/Takayama/Gero, Ikawa/Mitane and
   Narita volume searches are completed without new direct hosts. Chiba's
   general pre-merger-office policy is not individual branch-host proof.
   Kashiwa's adopted plan/appendix text search is
   finished without host proof; seek another direct source and do not equate
   the 2014 generic seismometer visit with today's reporting meter. Recover the
   Yamanashi diagram and verify current host continuity for the remaining
   Yamanashi stations. Then seek the remaining Saitama inventory rows and direct evidence for the remaining
   Tokyo, Kyoto and Nagahama sites,
   then following the unfinished relocation, Utsunomiya, Mito-table,
   Okinawa procurement, and Gifu maintenance-specification leads
   recorded in the earlier continuation checkpoints, the Date relocation lead
   and further Akita host evidence, then prefectural maintenance
   specifications and direct municipal evidence in still-unfilled prefectures.
   Do not treat a former or
   relocated office as a current station placement without direct evidence.
2. Preserve any former or relocated facility record without an address unless a
   source specifically publishes the relevant historic or current host-site
   address.
3. For each subsequent station, first seek an official installation address or
   facility identity. Record verified evidence in
   `station_metadata_sources.json`, but never infer a placement from
   coordinates, Street View, nearby facilities, or a generic municipality
   statement.
4. After each bounded batch, run the JSON address/precision consistency check.
   Do not re-read or update the workbook for this phase. The station-details APK
   projection will refresh automatically on the next build.

## Logical changes and Git state

- Research artifacts were committed as `15adfa0` and `5bf125a`, both titled
  `Prepared sources for better English-name association for stations.`
- `5bf125a` also added `/tools/source/mt_town_all.csv` to `.gitignore`.
- The 2 December checkpoint is on local `main` at `3ce1169`. The November
  catalogue implementation and placement research are local changes. The
  station JSON SHA-256 is
  `5EAB643652179318FA6DA1C84F1F333894AB28792228F781394349DC0747F2B2`.
- The 21 November checkpoint was recorded on local `main` at `3ce1169`.
  The placement JSON is an uncommitted local change. Its SHA-256 is
  `59E51A76019B845B3B39776E8060D30C6156BB81221F5F5F4634A3FFCB3C7146`.
- The 22 November checkpoint is on local `main` at `3ce1169`. The
  station metadata JSON is an uncommitted local change. Its SHA-256 is
  `FDC97A2CE7883FE0C2EC801387C72DC5A038730DA93B510AF669E91110DBC07F`.
- The previous 28 November checkpoint is on local `main` at `3ce1169`. The
  uncommitted station metadata JSON has SHA-256
  `C5F5BA439C5B46D10A5AB808D753C761EFEB15DCFF7361D77EE64239134A8885`.
- The preceding 28 November checkpoint is on local `main` at `3ce1169`.
  The uncommitted station metadata JSON has SHA-256
  `40AD22DF6050A9EDBF14757BECB78FF32728D87E83313DBA34D3D64FC003E028`.
- The preceding 28 November checkpoint is on local `main` at `3ce1169`.
  The uncommitted station metadata JSON has SHA-256
  `9552BA894CD5AAF317BA5798A3A1EB09BA38DFB5A9FD6CCCD2ED2D32098F465B`.
- The previous workstream update on 28 November was on local `main` at `3ce1169`.
  The uncommitted station metadata JSON then had SHA-256
  `C596278C4654D1D87F7BF6D1EECA46BC705774264E0AB64A035BC30D74693777`.
- The preceding 28 November checkpoint is on local `main` at `3ce1169`.
  The uncommitted station metadata JSON then had SHA-256
  `8DA8AFB03A9DB20432D637FC5E34FAC46BC6CD1EEC32A467B079AA3B8D9FDB09`.
- The preceding 28 November checkpoint is on local `main` at `3ce1169`.
  The uncommitted station metadata JSON then had SHA-256
  `9E60DD165D305607A83BFE3735009EB0FF3F85A02A8848CF8A07316FFE7DE3B9`.
- The preceding 28 November checkpoint is on local `main` at `3ce1169`.
  The uncommitted station metadata JSON then had SHA-256
  `0E7830C8E5D0C6E171E4D52E417AB06C00ABF44899A3CE730317456721A5BFD2`.
- The preceding 28 November checkpoint is on local `main` at `3ce1169`.
  The uncommitted station metadata JSON then had SHA-256
  `EF6AA4C2F45D2CAE1F1DDB3213E8053347792011FF5B4CC9328E8F826528269E`.
- The previous 28 November checkpoint is on local `main` at `3ce1169`.
  The uncommitted station metadata JSON has SHA-256
  `8674BBA794329C8114986E6BBBB65F52F3A955C85D00FAC3E8D835AE4FBF521A`.
- The previous 28 November checkpoint is on local `main` at `3ce1169`.
  The uncommitted station metadata JSON has SHA-256
  `4A83D28066EFC11BF6EDF18332391E0C1F172472EFC73BD7A2397549F35EA2C1`.
- The last 28 November checkpoint is on local `main` at `3ce1169`.
  The uncommitted station metadata JSON has SHA-256
  `3B21CF50EFAB6F66B1FE835F1C6F198713F2A69D86DF519C5B6BAB12E69E2030`.
- The preceding 29 November checkpoint is on local `main` at `3ce1169`.
  The uncommitted station metadata JSON had SHA-256
  `1B98313C687CCFD2BD75D7CAD85C23235BCD47CA0F8779884C73B703CAAB7331`.
- The earlier 29 November checkpoint is on local `main` at `3ce1169`.
  The uncommitted station metadata JSON has SHA-256
  `FDB9AB655B93BEE55DA02096EA8B3AEC352C49708D1AA9B6FCEB788668488F6D`.
- The previous 29 November checkpoint is on local `main` at `3ce1169`.
  The uncommitted station metadata JSON had SHA-256
  `9355821FD9EADAF0EB89A3C42F7F974B0F052800D6BA27094465A15DFE9B3A77`.
- The previous 29 November checkpoint is on local `main` at `3ce1169`.
  The uncommitted station metadata JSON then had SHA-256
  `8D758E5C24CD53B2BC59A836B5D6B15672ED7748EC2E844826BA0520AF1EB3CF`.
- The preceding 29 November checkpoint was on local `main` at `3ce1169`.
  The uncommitted station metadata JSON then had SHA-256
  `BFFDE870A9A20B19FACDC09CFAF0576066824A427932B80E090B2E0AB0CB9718`.
- The latest 29 November checkpoint is on local `main` at `3ce1169`.
  The uncommitted station metadata JSON has SHA-256
  `0C19CFFE207B1172578229E9F85CD6A6EDCCFEF4CAF817504E6514542DBD01D0`.
- At the station-card implementation checkpoint, the app was `0.9.84aa` /
  versionCode `206`. The changelog entry at that checkpoint
  records the active station-name implementation and the unapproved station-card
  hotfix.
- The station-code resolver now drives English observed-station rows and idle and
  report map labels. The baseline resource was deliberately moved out of the APK
  to `outputs/station-name-audit/station_english_names_baseline.json`.
- Placement research is maintained in the metadata JSON only; its exact-address
  entries require both a direct station-to-facility mapping and a published
  official address.
- No source metadata row was edited for the station-card or administrative
  projection implementations. The build-derived compact resource is generated
  below `app/build/` and is not a second hand-maintained source.
- Placement research remains uncommitted in the existing dirty local worktree.
  Earlier recorded batches include 39 directly mapped Nara Prefecture
  seismic-network stations, after the 21 Fukui Prefecture stations and `2520431`
  at Azuchi Community Center. This continuation update is coordination-only: it
  does not alter release metadata or the changelog.
- An earlier research checkpoint added Ohtawara Honcho's main-hall host-site address
  and Yuzukami's qualified provenance in one placement script, plus Fujisato's
  recovered-plan provenance-only script. The preceding Senju address, Akabane
  facility-only identity, and Mimasaka/Onojo/Yamanakako provenance remain saved.
  Hommachi's and Kawasato's addresses and the three Miyazaki
  historical/current-address qualifications remain saved; the latter leave all
  placement fields unchanged. With Hashima's saved relocation provenance, script
   totals reached 97 (82 placement and 15 provenance-only). Tsuchiura Fujisawa
   and Yonabaru Ueyonabaru brought cumulative promotions to 227 at that checkpoint.
  Oita's current-host continuity gap and Tokai's completed move without a named
  destination remain provenance-only. The preceding 16 exact-address
  additions in three placement scripts remain saved. Mimasaka's
  provenance-only relocation/planned-host note, Fujiwara's
  ambiguity evidence, Mihama Town Hall's exact
  placement, Iga Shijukucho's relocation-only note, the four Kanagawa exact
  placements and Nihonodori's facility-only record are preserved. The latest
  placement coverage is listed under Current unfinished point above.
  The formerly pending ten-station fire-host script is applied and included;
   Arakawa's later exact-address entry uses the former Disaster Prevention
  Center, now the City Hall Annex. Yashio's
   facility and address are recorded in the latest checkpoint above.
  Previously unsaved Saitama town/fire/branch leads are now saved as listed above;
  remaining relocation cases and latest search-only leads are excluded from totals.
  Completed searches, source-age qualifications and the
  next public/direct-source leads are recorded above. This requested
  documentation checkpoint updates this workstream and its `WORKSTREAMS.md`
  index only;
  no workbook, runtime resource, release metadata, changelog, or unrelated file
  was changed.
  The station JSON SHA-256 at the earlier 14 November documentation checkpoint was
  `0F2B22FF7B1BBE7049F7460164C80E151568F3CE91DE8E7569F124DFD809F60A`.
