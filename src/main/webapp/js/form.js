import { ValidateForm } from "./validators/ValidateForm.js";
import { OptionsValidator } from "./validators/OptionsValidator.js";
import { RangeValidator } from "./validators/RangeValidator.js";

const Y_OPTIONS = [-3, -2, -1, 0, 1, 2, 3, 4, 5];

const validator = new ValidateForm(
  new RangeValidator(-3, 3),
  new OptionsValidator(Y_OPTIONS),
  new RangeValidator(2, 5)
);

const form = document.getElementById("point-form");
const errorBox = document.getElementById("form-error");

form.addEventListener("submit", (event) => {
  const result = validator.validateForm(
    form.elements["x"].value.trim(),
    form.elements["y"].value,
    form.elements["r"].value.trim()
  );

  if (!result.isValid) {
    event.preventDefault();
    errorBox.textContent = Object.values(result.errors).join(" ");
  } else {
    errorBox.textContent = "";
  }
});
