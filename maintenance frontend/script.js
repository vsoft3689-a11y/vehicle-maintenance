const baseURL = "http://localhost:2525/api";

// ================= USERS =================
async function fetchUsers() {
  const res = await fetch(`${baseURL}/users`);
  const data = await res.json();
  const table = document.getElementById("userTable");
  table.innerHTML = data.map(u => `
    <tr>
      <td>${u.id}</td><td>${u.name}</td><td>${u.email}</td><td>${u.role}</td>
      <td><button class="btn btn-sm btn-danger" onclick="deleteUser(${u.id})">X</button></td>
    </tr>`).join("");
}

async function addUser(e) {
  e.preventDefault();
  const user = {
    name: name.value,
    email: email.value,
    password: password.value,
    role: role.value
  };
  await fetch(`${baseURL}/users`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(user)
  });
  fetchUsers();
  e.target.reset();
}

async function deleteUser(id) {
  await fetch(`${baseURL}/users/${id}`, { method: "DELETE" });
  fetchUsers();
}

// ================= VEHICLES =================
async function fetchVehicles() {
  const res = await fetch(`${baseURL}/vehicles`);
  const data = await res.json();
  const table = document.getElementById("vehicleTable");
  table.innerHTML = data.map(v => `
    <tr>
      <td>${v.id}</td><td>${v.vehicleNo}</td><td>${v.brand}</td><td>${v.model}</td><td>${v.user?.id}</td>
      <td><button class="btn btn-sm btn-danger" onclick="deleteVehicle(${v.id})">X</button></td>
    </tr>`).join("");
}

async function addVehicle(e) {
  e.preventDefault();
  const vehicle = {
    vehicleNo: vehicleNo.value,
    brand: brand.value,
    model: model.value,
    purchaseDate: purchaseDate.value,
    user: { id: userId.value }
  };
  await fetch(`${baseURL}/vehicles`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(vehicle)
  });
  fetchVehicles();
  e.target.reset();
}

async function deleteVehicle(id) {
  await fetch(`${baseURL}/vehicles/${id}`, { method: "DELETE" });
  fetchVehicles();
}

// ================= MAINTENANCE =================
async function fetchMaintenance() {
  const res = await fetch(`${baseURL}/maintenance`);
  const data = await res.json();
  const table = document.getElementById("maintenanceTable");
  table.innerHTML = data.map(m => `
    <tr>
      <td>${m.id}</td><td>${m.vehicle?.id}</td><td>${m.serviceType}</td><td>${m.serviceDate}</td><td>${m.cost}</td><td>${m.status}</td>
      <td><button class="btn btn-sm btn-danger" onclick="deleteMaintenance(${m.id})">X</button></td>
    </tr>`).join("");
}

async function addMaintenance(e) {
  e.preventDefault();
  const maintenance = {
    vehicle: { id: vehicleId.value },
    serviceType: serviceType.value,
    serviceDate: serviceDate.value,
    cost: cost.value,
    status: status.value
  };
  await fetch(`${baseURL}/maintenance`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(maintenance)
  });
  fetchMaintenance();
  e.target.reset();
}

async function deleteMaintenance(id) {
  await fetch(`${baseURL}/maintenance/${id}`, { method: "DELETE" });
  fetchMaintenance();
}

// ================= REMINDERS =================
async function fetchReminders() {
  const res = await fetch(`${baseURL}/reminders`);
  const data = await res.json();
  const table = document.getElementById("reminderTable");
  table.innerHTML = data.map(r => `
    <tr>
      <td>${r.id}</td><td>${r.vehicle?.id}</td><td>${r.nextServiceDate}</td><td>${r.message}</td>
      <td><button class="btn btn-sm btn-danger" onclick="deleteReminder(${r.id})">X</button></td>
    </tr>`).join("");
}

async function addReminder(e) {
  e.preventDefault();
  const reminder = {
    vehicle: { id: vehicleIdR.value },
    nextServiceDate: nextServiceDate.value,
    message: message.value
  };
  await fetch(`${baseURL}/reminders`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(reminder)
  });
  fetchReminders();
  e.target.reset();
}

async function deleteReminder(id) {
  await fetch(`${baseURL}/reminders/${id}`, { method: "DELETE" });
  fetchReminders();
}
