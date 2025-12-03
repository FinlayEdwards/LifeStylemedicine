const goalModal = document.getElementById("goalModal");
const reflectionModal = document.getElementById("reflectionModal");

const closeGoalModal = document.getElementById("closeGoalModal");
const closeReflectionModal = document.getElementById("closeReflectionModal");

const saveReflectionBtn = document.getElementById("saveReflectionBtn");
const viewReflectionBtn = document.getElementById("viewReflectionBtn");
const checkbox = document.getElementById("goalCompleteCheckbox");

let selectedCard = null;
let selectedTaskId = null;

document.querySelectorAll(".card").forEach(card => {
    card.addEventListener("click", async () => {
        selectedCard = card;
        selectedTaskId = Number(card.dataset.goalId);

        document.getElementById("goalTitle").innerText = card.dataset.goalTitle;

        checkbox.parentElement.style.display = "none";
        viewReflectionBtn.style.display = "none";

        const response = await fetch(`/api/reflections/task/${selectedTaskId}`);
        const reflection = response.ok ? await response.json() : { exists: false };

        if (card.dataset.completed === "true" || reflection.exists) {
            viewReflectionBtn.style.display = "inline-block";
        } else {
            checkbox.checked = false;
            checkbox.parentElement.style.display = "flex";
        }

        goalModal.style.display = "block";
    });
});

closeGoalModal.onclick = () => (goalModal.style.display = "none");

checkbox.addEventListener("change", () => {
    if (checkbox.checked) {
        goalModal.style.display = "none";
        reflectionModal.style.display = "block";
        reflectionModal.dataset.taskId = selectedTaskId;
    }
});

saveReflectionBtn.onclick = async () => {
    const content = document.getElementById("reflectionText").value.trim();
    if (!content) return alert("Please write a reflection.");

    const dataToSend = {
        userId: Number(selectedCard.dataset.userId ?? 1),
        taskId: selectedTaskId,
        content
    };

    const response = await fetch("/api/reflections/save", {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify(dataToSend)
    });

    if (!response.ok) return alert("Error saving reflection.");

    selectedCard.dataset.completed = "true";
    selectedCard.querySelector(".completed-badge.incomplete")?.remove();
    selectedCard.insertAdjacentHTML("afterbegin", `
        <span class="completed-badge completed">✔ Completed</span>
    `);

    const completedSection = document.getElementById("completed-weekly-list");
    if (completedSection) completedSection.appendChild(selectedCard);

    reflectionModal.style.display = "none";
    document.getElementById("reflectionText").value = "";
};

viewReflectionBtn.onclick = async () => {
    const response = await fetch(`/api/reflections/task/${selectedTaskId}`);
    const reflection = await response.json();
    if (!reflection.exists) return;

    reflectionText.value = reflection.content;
    reflectionText.disabled = true;
    saveReflectionBtn.style.display = "none";

    goalModal.style.display = "none";
    reflectionModal.style.display = "block";
};

closeReflectionModal.onclick = () => {
    reflectionModal.style.display = "none";
    reflectionText.disabled = false;
    saveReflectionBtn.style.display = "inline-block";
};
