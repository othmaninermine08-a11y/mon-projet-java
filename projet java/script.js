let voyagesData = [];

let mesReservations = [
  {
    titre: "Paris",
    dates: "15/07/2025 - 20/07/2025",
    prix: 1200,
    statut: "Confirmée",
    class: "confirmed",
  },
  {
    titre: "Istanbul",
    dates: "10/08/2025 - 16/08/2025",
    prix: 1500,
    statut: "En attente",
    class: "pending",
  },
];

let currentUnitPrice = 1500;
let currentBookingTitle = "Rome";

const infosTemporaires = [
  {
    duree: "5 jours",
    note: "4.8",
    depart: "15/07/2026",
    retour: "20/07/2026",
    img: "https://images.unsplash.com/photo-1502602898657-3e91760cbb34?w=600",
  },
  {
    duree: "7 jours",
    note: "4.9",
    depart: "10/08/2026",
    retour: "17/08/2026",
    img: "https://images.unsplash.com/photo-1524231757912-21f4fe3a7200?w=600",
  },
  {
    duree: "6 jours",
    note: "4.7",
    depart: "20/09/2026",
    retour: "26/09/2026",
    img: "https://images.unsplash.com/photo-1512453979798-5ea266f8880c?w=600",
  },
];

async function chargerVoyages() {
  const container = document.getElementById("voyages-container");

  container.innerHTML = "<p>Chargement des voyages...</p>";

  try {
    const response = await fetch("VoyageServlet");
    alert("Status: " + response.status);
    if (!response.ok) {
      throw new Error("Erreur HTTP : " + response.status);
    }

    const data = await response.json();

    if (!Array.isArray(data)) {
      throw new Error("Format des données incorrect.");
    }

    voyagesData = data.map((v, index) => {
      const infos = infosTemporaires[index % infosTemporaires.length];

      return {
        id: v.numeroVoyage,
        titre: v.ville,
        duree: infos.duree,
        prix: v.prix,
        note: infos.note,
        depart: infos.depart,
        retour: infos.retour,
        places: v.nombrePlace,
        desc: v.description,
        img: infos.img,
      };
    });

    renderVoyages();
    renderAdminVoyages();
  } catch (error) {
    console.error("Erreur de chargement :", error);
    container.innerHTML =
      "<p>Impossible de charger les voyages depuis le serveur.</p>";
  }
}

function navigateTo(pageId) {
  document
    .querySelectorAll("#client-space .page")
    .forEach((p) => p.classList.remove("active"));
  document.getElementById(pageId).classList.add("active");
  window.scrollTo(0, 0);
}

function navigateAdmin(pageId) {
  document
    .querySelectorAll("#admin-space .page")
    .forEach((p) => p.classList.remove("active"));
  document.getElementById(pageId).classList.add("active");
  window.scrollTo(0, 0);
}

function switchMode(mode) {
  if (mode === "client") {
    document.getElementById("client-space").style.display = "block";
    document.getElementById("admin-space").style.display = "none";
    document.getElementById("btn-mode-client").classList.add("active");
    document.getElementById("btn-mode-admin").classList.remove("active");
  } else {
    document.getElementById("client-space").style.display = "none";
    document.getElementById("admin-space").style.display = "block";
    document.getElementById("btn-mode-admin").classList.add("active");
    document.getElementById("btn-mode-client").classList.remove("active");
  }
}

function renderVoyages(list = voyagesData) {
  const container = document.getElementById("voyages-container");

  if (list.length === 0) {
    container.innerHTML = "<p>Aucun voyage disponible.</p>";
    return;
  }

  container.innerHTML = list
    .map(
      (v) => `
        <div class="voyage-card">
            <img src="${v.img}" alt="${v.titre}">
            <div class="voyage-info">
                <h3>${v.titre}</h3>
                <p>${v.duree}</p>
                <div class="voyage-price">${v.prix} DT</div>
                <button class="btn btn-dark btn-full" onclick="showDetails(${v.id})">Voir détails</button>
            </div>
        </div>
    `
    )
    .join("");
}

function filterVoyages() {
  const query = document.getElementById("search-voyage").value.toLowerCase();
  const filtered = voyagesData.filter((v) =>
    v.titre.toLowerCase().includes(query)
  );
  renderVoyages(filtered);
}

function showDetails(id) {
  const v = voyagesData.find((item) => item.id === id);

  if (!v) {
    return;
  }

  const content = document.getElementById("voyage-details-content");

  content.innerHTML = `
        <img src="${v.img}" alt="${v.titre}">
        <div class="details-body">
            <h2>${v.titre}</h2>
            <p style="color:#f59e0b;">★★★★★ (${v.note})</p>
            <p style="margin-top:10px;">${v.desc}</p>
            <div class="details-meta">
                <div><i class="fa-solid fa-calendar"></i> Départ : ${v.depart}</div>
                <div><i class="fa-solid fa-calendar-check"></i> Retour : ${v.retour}</div>
                <div><i class="fa-solid fa-users"></i> Places : ${v.places}</div>
            </div>
            <div class="details-footer">
                <strong style="font-size:1.4rem; color:#0a2e65;">${v.prix} DT</strong>
                <button class="btn btn-dark" onclick="openBooking('${v.titre}', ${v.prix}, '${v.img}')">Réserver</button>
            </div>
        </div>
    `;

  navigateTo("details-voyage");
}

function openBooking(title, price, img) {
  currentBookingTitle = title;
  currentUnitPrice = price;

  document.getElementById("book-title").innerText = title;
  document.getElementById("book-unit-price").innerText = price;
  document.getElementById("book-img").src = img;
  document.getElementById("book-qty").value = 1;

  updateTotalPrice();
  navigateTo("reservation");
}

function updateTotalPrice() {
  const qty = Number(document.getElementById("book-qty").value);
  document.getElementById("book-total-price").innerText =
    currentUnitPrice * qty;
}

function confirmBooking() {
  const qty = Number(document.getElementById("book-qty").value);

  if (qty <= 0 || !Number.isInteger(qty)) {
    alert("Veuillez choisir un nombre de personnes valide.");
    return;
  }

  const total = currentUnitPrice * qty;

  mesReservations.unshift({
    titre: currentBookingTitle,
    dates: "Date à confirmer",
    prix: total,
    statut: "Confirmée",
    class: "confirmed",
  });

  renderUserBookings();
  alert("Réservation confirmée avec succès !");
  navigateTo("mes-reservations");
}

function renderUserBookings() {
  const list = document.getElementById("user-bookings-list");

  list.innerHTML = mesReservations
    .map(
      (b, index) => `
        <div class="booking-item">
            <div>
                <h4>${b.titre}</h4>
                <p style="font-size:0.85rem; color:#64748b;">${b.dates}</p>
                <strong>Prix : ${b.prix} DT</strong>
            </div>
            <div style="text-align:right;">
                <span class="status ${b.class}">${b.statut}</span><br><br>
                <button class="btn btn-danger btn-sm" onclick="cancelBooking(${index})">Annuler</button>
            </div>
        </div>
    `
    )
    .join("");
}

function cancelBooking(index) {
  mesReservations.splice(index, 1);
  renderUserBookings();
}

function renderAdminVoyages() {
  const tbody = document.getElementById("admin-voyages-tbody");

  tbody.innerHTML = voyagesData
    .map(
      (v, i) => `
        <tr>
            <td>${v.titre}</td>
            <td>${v.depart}</td>
            <td>${v.prix} DT</td>
            <td>
                <i class="fa-solid fa-pen edit-icon" onclick="alert('Modifier ${v.titre}')"></i>
                <i class="fa-solid fa-trash del-icon" onclick="deleteAdminVoyage(${i})"></i>
            </td>
        </tr>
    `
    )
    .join("");
}

function deleteAdminVoyage(index) {
  voyagesData.splice(index, 1);
  renderAdminVoyages();
  renderVoyages();
}

function addAdminVoyage() {
  const dest = prompt("Nom de la destination :");
  const prix = prompt("Prix en DT :");

  if (dest && prix && !isNaN(prix) && Number(prix) > 0) {
    voyagesData.push({
      id: Date.now(),
      titre: dest,
      duree: "6 jours",
      prix: Number(prix),
      note: "4.9",
      depart: "15/08/2025",
      retour: "21/08/2025",
      places: 15,
      desc: "Nouvelle destination ajoutée par l'administrateur.",
      img: "https://images.unsplash.com/photo-1476514525535-07fb3b4ae5f1?w=600",
    });

    renderAdminVoyages();
    renderVoyages();
  }
}

function handleLogin(e) {
  e.preventDefault();
  alert("Bienvenue Nermine !");
  navigateTo("accueil");
}

function handleRegister(e) {
  e.preventDefault();
  alert("Compte créé avec succès !");
  navigateTo("connexion");
}

window.onload = () => {
  alert("Window loaded");
  renderUserBookings();
  chargerVoyages();
};
