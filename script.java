const form = document.getElementById("todo-form");
const todoInput = document.getElementById("todo-input");
const dateInput = document.getElementById("date-input");
const todoList = document.getElementById("todo-list");
const filterBtn = document.getElementById("filter-btn");
const deleteAllBtn = document.getElementById("delete-all-btn");

let todos = [];

// Render list
function renderTodos(list) {
  todoList.innerHTML = "";

  if (list.length === 0) {
    todoList.innerHTML = `<tr><td colspan="4" class="empty">No task found</td></tr>`;
    return;
  }

  list.forEach((todo, index) => {
    const row = document.createElement("tr");

    row.innerHTML = `
      <td>${todo.task}</td>
      <td>${todo.date}</td>
      <td>${todo.done ? "✅ Done" : "⏳ Pending"}</td>
      <td>
        <button class="done-btn" onclick="markDone(${index})">Done</button>
        <button class="delete-btn" onclick="deleteTodo(${index})">Delete</button>
      </td>
    `;

    todoList.appendChild(row);
  });
}

// Add new todo
form.addEventListener("submit", (e) => {
  e.preventDefault();

  const task = todoInput.value.trim();
  const date = dateInput.value;

  if (!task || !date) {
    alert("Please enter a task and select a date!");
    return;
  }

  todos.push({ task, date, done: false });
  todoInput.value = "";
  dateInput.value = "";

  renderTodos(todos);
});

// Mark done
function markDone(index) {
  todos[index].done = true;
  renderTodos(todos);
}

// Delete single todo
function deleteTodo(index) {
  todos.splice(index, 1);
  renderTodos(todos);
}

// Filter today
filterBtn.addEventListener("click", () => {
  const today = new Date().toISOString().split("T")[0];
  const filtered = todos.filter(todo => todo.date === today);
  renderTodos(filtered);
});

// Delete all
deleteAllBtn.addEventListener("click", () => {
  if (confirm("Are you sure to delete all todos?")) {
    todos = [];
    renderTodos(todos);
  }
});

// Initial render
renderTodos(todos);
