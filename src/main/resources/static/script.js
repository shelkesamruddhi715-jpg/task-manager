const API_URL = "http://localhost:9090/tasks";

// Load tasks on page load
window.onload = getTasks;

// GET TASKS
async function getTasks() {
    try {
        const res = await fetch(API_URL);
        const tasks = await res.json();

        const list = document.getElementById("taskList");
        list.innerHTML = "";

        tasks.forEach(task => {
            const li = document.createElement("li");
            li.innerHTML = `
                ${task.title}
                <button class="delete-btn" onclick="deleteTask(${task.id})">X</button>
            `;
            list.appendChild(li);
        });

    } catch (error) {
        console.log("Error fetching tasks:", error);
    }
}

// ADD TASK
async function addTask() {
    const input = document.getElementById("taskInput");
    const title = input.value;

    if (title === "") return alert("Enter task!");

    try {
        await fetch(API_URL, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({ title: title })
        });

        input.value = "";
        getTasks();

    } catch (error) {
        console.log("Error adding task:", error);
    }
}

// DELETE TASK
async function deleteTask(id) {
    try {
        await fetch(`${API_URL}/${id}`, {
            method: "DELETE"
        });

        getTasks();

    } catch (error) {
        console.log("Error deleting task:", error);
    }
}