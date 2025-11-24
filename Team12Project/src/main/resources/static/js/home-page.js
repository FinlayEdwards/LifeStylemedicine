const goalModal = document.getElementById("goalModal");
const reflectionModal = document.getElementById("reflectionModal");

const closeGoalModal = document.getElementById("closeGoalModal");
const closeReflectionModal = document.getElementById("closeReflectionModal");

const saveReflectionBtn = document.getElementById("saveReflectionBtn");

document.querySelectorAll(".card").forEach(card => {
    card.addEventListener("click", () => {
        const title = card.dataset.goalTitle;
        const desc = card.dataset.goalDesc;

        document.getElementById("goalTitle").innerText = title;
        document.getElementById("goalDescription").innerText = desc;

        goalModal.style.display = "block";

        document.getElementById("goalCompleteCheckbox").checked = false;
    });
});

closeGoalModal.onclick = () => {
    goalModal.style.display = "none";
};



document.getElementById("goalCompleteCheckbox").addEventListener("change", (e) => {
    if (e.target.checked) {
        goalModal.style.display = "none";
        reflectionModal.style.display = "block";
    }
});


saveReflectionBtn.onclick = async () => {

    const content = document.getElementById("reflectionText").value;

    const reflectionData = {
        userId: 1,
        weekNumber: 3,
        content: content
    };

    const response = await fetch('/api/reflections/save', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(reflectionData)
    });

    if (response.ok) {
        alert("Reflection saved!");
        reflectionModal.style.display = "none";
        document.getElementById("reflectionText").value = "";
    } else {
        alert("Error saving reflection.");
    }
};

closeReflectionModal.onclick = () => {
    reflectionModal.style.display = "none";
};
