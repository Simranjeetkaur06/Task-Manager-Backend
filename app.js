const API = 'http://localhost:8080/api/v1';

// Tab switch
function showTab(tab) {
    document.getElementById('loginForm').style.display =
        tab === 'login' ? 'block' : 'none';
    document.getElementById('registerForm').style.display =
        tab === 'register' ? 'block' : 'none';
    document.querySelectorAll('.tab').forEach((t, i) => {
        t.classList.toggle('active',
            (tab === 'login' && i === 0) ||
            (tab === 'register' && i === 1));
    });
}

function showMessage(msg, type) {
    const el = document.getElementById('message');
    el.style.display = 'block';
    el.className = `message ${type}`;
    el.textContent = msg;
}

// Register
async function register() {
    const body = {
        name: document.getElementById('regName').value,
        email: document.getElementById('regEmail').value,
        password: document.getElementById('regPassword').value,
        role: document.getElementById('regRole').value
    };
    try {
        const res = await fetch(`${API}/auth/register`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(body)
        });
        const data = await res.json();
        if (res.ok) {
            showMessage('Registered! Please login.', 'success');
            showTab('login');
        } else {
            showMessage(data.message || 'Error!', 'error');
        }
    } catch (e) {
        showMessage('Server error!', 'error');
    }
}

// Login
async function login() {
    const body = {
        email: document.getElementById('loginEmail').value,
        password: document.getElementById('loginPassword').value
    };
    try {
        const res = await fetch(`${API}/auth/login`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(body)
        });
        const data = await res.json();
        if (res.ok) {
            localStorage.setItem('token', data.token);
            localStorage.setItem('name', data.name);
            localStorage.setItem('role', data.role);
            window.location.href = 'dashboard.html';
        } else {
            showMessage('Invalid credentials!', 'error');
        }
    } catch (e) {
        showMessage('Server error!', 'error');
    }
}

// Logout
function logout() {
    localStorage.clear();
    window.location.href = 'index.html';
}

// Dashboard functions
if (window.location.href.includes('dashboard')) {
    const token = localStorage.getItem('token');
    if (!token) window.location.href = 'index.html';

    document.getElementById('welcomeMsg').textContent =
        `Welcome, ${localStorage.getItem('name')}
         (${localStorage.getItem('role')})`;

    loadTasks();
}

async function loadTasks() {
    const token = localStorage.getItem('token');
    const res = await fetch(`${API}/tasks`, {
        headers: { 'Authorization': `Bearer ${token}` }
    });
    const tasks = await res.json();
    const container = document.getElementById('tasksContainer');

    if (tasks.length === 0) {
        container.innerHTML =
            '<p style="color:#aaa;">No tasks yet. Add one!</p>';
        return;
    }

    container.innerHTML = tasks.map(task => `
        <div class="task-card">
            <h3>${task.title}</h3>
            <p>${task.description || 'No description'}</p>
            <span class="status ${task.status}">${task.status}</span>
            <br>
            <button class="btn-delete"
                onclick="deleteTask(${task.id})">🗑️ Delete</button>
        </div>
    `).join('');
}

async function addTask() {
    const token = localStorage.getItem('token');
    const body = {
        title: document.getElementById('taskTitle').value,
        description: document.getElementById('taskDesc').value,
        status: document.getElementById('taskStatus').value
    };
    await fetch(`${API}/tasks`, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
            'Authorization': `Bearer ${token}`
        },
        body: JSON.stringify(body)
    });
    document.getElementById('taskTitle').value = '';
    document.getElementById('taskDesc').value = '';
    loadTasks();
}

async function deleteTask(id) {
    const token = localStorage.getItem('token');
    await fetch(`${API}/tasks/${id}`, {
        method: 'DELETE',
        headers: { 'Authorization': `Bearer ${token}` }
    });
    loadTasks();
}