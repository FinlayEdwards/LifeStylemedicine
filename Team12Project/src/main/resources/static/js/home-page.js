
    const modal = document.getElementById("reflectionModal");
    const openBtn = document.getElementById("openModalBtn");
    const closeBtn = document.getElementById("closeModalBtn");
    const saveBtn = document.getElementById("saveReflectionBtn");

    openBtn.onclick = () => modal.style.display = "block";


    closeBtn.onclick = () => modal.style.display = "none";

    saveBtn.onclick = async () => {
    const content = document.getElementById("reflectionText").value;

    const reflectionData = {
    userId: 1,          // temporary until login system is ready
    weekNumber: 3,
    content: content
};

    const response = await fetch('/api/reflections/save', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(reflectionData)
});

    if (response.ok) {
    alert("Reflection saved successfully!");
    modal.style.display = "none";
    document.getElementById("reflectionText").value = "";
} else {
    alert("Error saving reflection.");
}
};
