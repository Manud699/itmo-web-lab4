const formatter = new Intl.DateTimeFormat("sv-SE", { dateStyle: "short", timeStyle: "medium" });

const statsList = document.getElementById("stats");
const total = document.getElementById("stat-total");
const hits = document.getElementById("stat-hits");
const misses = document.getElementById("stat-misses");
const lastCleared = document.getElementById("stat-last-cleared");

function formatDate(isoDate) {
  return isoDate === null ? "Never" : formatter.format(new Date(isoDate));
}

function showStatistics(stats) {
  total.textContent = stats.total;
  hits.textContent = stats.hits;
  misses.textContent = stats.misses;
  lastCleared.textContent = formatDate(stats.lastClearedAt);
}

const source = new EventSource(statsList.dataset.streamUrl);
source.addEventListener("stats", event => showStatistics(JSON.parse(event.data)));
