const API_URL = "http://localhost:8081/department/v1";

async function loadDepartments() {
    const response = await fetch(`${API_URL}/getAll`);
    const depts = await response.json();
    const tbody = document.getElementById('deptBody');
    if (!tbody) return;
    tbody.innerHTML = depts.map(d => `
        <tr>
            <td>${d.id}</td>
            <td>${d.name}</td>
            <td>${d.manager}</td>
            <td>${d.location}</td>
            <td>${d.employeeCount}</td>
            <td>$${d.budget}</td>
            <td>
                <button class="btn btn-edit" onclick="goToEdit(${d.id})">Edit</button>
                <button class="btn btn-delete" onclick="deleteDepartment(${d.id})">Delete</button>
            </td>
        </tr>
    `).join('');
}

function goToEdit(id) { window.location.href = `add-department.html?edit=${id}`; }

async function prefillForm(id) {
    const response = await fetch(`${API_URL}/get/${id}`);
    const d = await response.json();
    document.getElementById('id').value = d.id;
    document.getElementById('id').disabled = true;
    document.getElementById('name').value = d.name;
    document.getElementById('manager').value = d.manager;
    document.getElementById('location').value = d.location;
    document.getElementById('employeeCount').value = d.employeeCount;
    document.getElementById('budget').value = d.budget;
}

async function saveDepartment(data, editId) {
    const url = editId ? `${API_URL}/update/${editId}` : `${API_URL}/addDepartment`;
    const method = editId ? 'PUT' : 'POST';
    const response = await fetch(url, {
        method: method,
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(data)
    });
    return response.ok;
}

async function deleteDepartment(id) {
    if (confirm("Delete this department?")) {
        await fetch(`${API_URL}/delete/${id}`, { method: 'DELETE' });
        loadDepartments();
    }
}
