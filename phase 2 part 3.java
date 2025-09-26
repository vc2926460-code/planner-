document.getElementById("financeForm").addEventListener("submit", function(e) {
  e.preventDefault();

  const income = parseFloat(document.getElementById("income").value);
  const expenses = parseFloat(document.getElementById("expenses").value);
  const goal = parseFloat(document.getElementById("goal").value);

  const savings = income - expenses;

  const summary = document.getElementById("summary");
  const tips = document.getElementById("tips");
  const output = document.getElementById("outputSection");

  if (savings <= 0) {
    summary.textContent = `⚠️ Your expenses are equal to or more than your income. Try cutting down on spending.`;
    tips.innerHTML = `
      <h3>Tips to Improve:</h3>
      <ul>
        <li>Track every rupee you spend.</li>
        <li>Cut unnecessary subscriptions or shopping.</li>
        <li>Try a no-spend week or limit cash withdrawals.</li>
      </ul>
    `;
  } else {
    const monthsToGoal = Math.ceil(goal / savings);
    summary.textContent = `✅ You can save ₹${savings.toLocaleString()} each month. You'll reach your goal of ₹${goal.toLocaleString()} in approximately ${monthsToGoal} month(s).`;

    tips.innerHTML = `
      <h3>Smart Saving Tips:</h3>
      <ul>
        <li>Put aside ₹${Math.round(savings / 4).toLocaleString()} every week.</li>
        <li>Use UPI apps with cashback offers.</li>
        <li>Review your expenses weekly and avoid impulse buys.</li>
      </ul>
    `;
  }

  output.style.display = "block";
});
