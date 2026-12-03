const formatter = new Intl.DateTimeFormat("sv-SE", { dateStyle: "short", timeStyle: "medium" });

document.querySelectorAll("time[datetime]").forEach(element => {
    element.textContent = formatter.format(new Date(element.dateTime));
});
