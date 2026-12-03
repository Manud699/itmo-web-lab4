import { CoordinatePlaneRenderer } from "./draw/CoordinatePlaneRenderer.js";
import { RangeValidator } from "./validators/RangeValidator.js";
import { AreaChecker } from "./model/AreaChecker.js";

const PRECISION = 3;
const Y_MIN = -3;
const Y_MAX = 5;

const renderer = new CoordinatePlaneRenderer("graph");
const areaChecker = new AreaChecker();
const xValidator = new RangeValidator(-3, 3);
const rValidator = new RangeValidator(2, 5);

const form = document.getElementById("point-form");
const rInput = form.elements["r"];
const errorBox = document.getElementById("form-error");

function currentR() {
  const result = rValidator.validate(rInput.value.trim());
  return result.isValid ? result.data : null;
}

function redraw() {
  const r = currentR();
  renderer.drawBaseGraph(r);
  document.querySelectorAll("#results-table tbody tr[data-x]").forEach(row => {
    const x = Number(row.dataset.x);
    const y = Number(row.dataset.y);
    const isHit = r === null ? row.dataset.hit === "true" : areaChecker.isHit(x, y, r);
    renderer.drawPoint(x, y, isHit);
  });
}

function sendPoint(x, y, r) {
  const query = new URLSearchParams({ x, y, r });
  window.location.assign(`${form.getAttribute("action")}?${query}`);
}

document.getElementById("graph").addEventListener("click", (event) => {
  const r = currentR();
  if (r === null) {
    errorBox.textContent = "Cannot determine the coordinates: set a valid R (2 … 5) first";
    return;
  }
  const point = renderer.toGraphCoordinates(event.clientX, event.clientY);
  const x = point.x.toFixed(PRECISION);
  const y = Math.round(point.y);

  if (!xValidator.validate(x).isValid || y < Y_MIN || y > Y_MAX) {
    errorBox.textContent = "The point is outside the allowed range: X in [-3, 3], Y in [-3, 5]";
    return;
  }
  errorBox.textContent = "";
  sendPoint(x, y, r);
});

rInput.addEventListener("input", redraw);
redraw();
