import fs from "node:fs/promises";
import path from "node:path";

const root = path.resolve(import.meta.dirname, "..", "..");
const sourcePath = path.join(root, "outputs", "station-name-audit", "station_metadata_sources.json");
const outputDir = path.join(root, "app", "src", "main", "res", "raw");

const source = JSON.parse(await fs.readFile(sourcePath, "utf8"));
if (!Array.isArray(source.stations) || source.stations.length !== 4361) {
  throw new Error(`Expected 4,361 active station source records; found ${source.stations?.length ?? 0}`);
}
if (!Array.isArray(source.retiredStations)) throw new Error("Missing historical station records");
const stations = [...source.stations, ...source.retiredStations];

function buildMap(field) {
  const names = {};
  for (const station of stations) {
    const code = String(station.code ?? "");
    const name = String(station[field] ?? "").trim();
    if (!/^\d{7}$/.test(code) || !name) {
      throw new Error(`Invalid ${field} entry for station ${code || "(missing code)"}`);
    }
    if (names[code]) throw new Error(`Duplicate station code ${code}`);
    names[code] = name;
  }
  return names;
}

// The original English-name snapshot is a separate archival artifact.
const names = buildMap("approvedEnglishName");
await fs.writeFile(
  path.join(outputDir, "station_english_names.json"),
  `${JSON.stringify({ version: 1, names }, null, 2)}\n`,
  "utf8",
);

console.log(JSON.stringify({ active: source.stations.length, historical: source.retiredStations.length }));
