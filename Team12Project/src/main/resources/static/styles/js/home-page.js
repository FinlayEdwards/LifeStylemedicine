document.addEventListener("DOMContentLoaded", () => {
    const goalModal = document.getElementById("goalModal");
    const reflectionModal = document.getElementById("reflectionModal");
    const closeGoalModal = document.getElementById("closeGoalModal");
    const closeReflectionModal = document.getElementById("closeReflectionModal");

    const goalCheckbox = document.getElementById("goalCompleteCheckbox");
    const saveReflectionBtn = document.getElementById("saveReflectionBtn");
    const viewReflectionBtn = document.getElementById("viewReflectionBtn");
    const reflectionText = document.getElementById("reflectionText");

    document.querySelectorAll(".card").forEach(async card => {
        const taskId = card.dataset.goalId;
        const response = await fetch(`/api/reflections/task/${taskId}`);
        if (response.ok) {
            const data = await response.json();
            if (data.exists) {
                card.querySelector(".completed-badge").style.display = "block";
            }
        }

        card.addEventListener("click", async () => {
            const title = card.dataset.goalTitle;
            const desc = card.dataset.goalDesc;

            goalModal.style.display = "block";
            reflectionModal.style.display = "none";
            goalCheckbox.checked = false;
            viewReflectionBtn.style.display = "none";

            document.getElementById("goalTitle").innerText = title;
            document.getElementById("goalDescription").innerText = desc;

            reflectionModal.dataset.taskId = taskId;

            const res = await fetch(`/api/reflections/task/${taskId}`);
            if (res.ok) {
                const reflection = await res.json();
                if (reflection.exists) {
                    viewReflectionBtn.style.display = "block";

                    viewReflectionBtn.onclick = () => {
                        goalModal.style.display = "none";
                        reflectionModal.style.display = "block";
                        reflectionText.value = reflection.content;
                        reflectionText.disabled = true;
                        saveReflectionBtn.style.display = "none";
                    };
                }
            }
        });
    });

    goalCheckbox.addEventListener("change", e => {
        if (e.target.checked) {
            goalModal.style.display = "none";
            reflectionModal.style.display = "block";
            reflectionText.disabled = false;
            saveReflectionBtn.style.display = "block";
        }
    });

    saveReflectionBtn.onclick = async () => {
        const content = reflectionText.value.trim();
        const taskId = reflectionModal.dataset.taskId;

        if (!content) {
            alert("Please enter a reflection!");
            return;
        }

        const response = await fetch("/api/reflections/save", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({
                userId: 1,
                taskId: Number(taskId),
                content: content
            })
        });

        if (response.ok) {
            alert("Reflection saved!");
            reflectionModal.style.display = "none";

            // Update UI without page reload ✔
            const card = document.querySelector(`.card[data-goal-id="${taskId}"]`);
            card.querySelector(".completed-badge").style.display = "block";
        }
    };

    closeGoalModal.onclick = () => goalModal.style.display = "none";
    closeReflectionModal.onclick = () => reflectionModal.style.display = "none";
});
