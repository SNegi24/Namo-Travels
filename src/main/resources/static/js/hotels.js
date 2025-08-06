document.addEventListener('DOMContentLoaded', () => {
    // --- DATA ---
    const hotelsData = [
        { name: "The Grand Palace", location: "Mumbai", rating: 5, price: "7,200", image: 'apartment' },
        { name: "Seaside Retreat", location: "Goa", rating: 4, price: "4,800", image: 'apartment' },
        { name: "Himalayan View", location: "Manali", rating: 4, price: "5,500", image: 'apartment' },
        { name: "Budget Stay Inn", location: "Delhi", rating: 3, price: "2,300", image: 'apartment' },
        { name: "Royal Orchid", location: "Jaipur", rating: 5, price: "6,800", image: 'apartment' },
        { name: "Lakeview Serenity", location: "Udaipur", rating: 4, price: "6,200", image: 'apartment' },
    ];

    // --- ELEMENTS ---
    const hotelsList = document.getElementById('hotels-list');
    const hotelSearchForm = document.getElementById('hotel-search-form');

    // --- FUNCTIONS ---
    function renderHotels(data = hotelsData) {
        if (!hotelsList) return;
        hotelsList.innerHTML = '';
        if (data.length === 0) {
            hotelsList.innerHTML = '<p class="section-subtitle">No hotels found. Please try another search.</p>';
            return;
        }

        data.forEach(h => {
            const stars = '⭐'.repeat(h.rating);
            const card = document.createElement('div');
            card.className = 'hotel-card fade-in';
            card.innerHTML = `
                <div class="hotel-card-content">
                    <div class="card-header">
                        <div>
                            <p class="card-title">${h.name}</p>
                            <p class="card-subtitle">${h.location}</p>
                        </div>
                        <span class="material-icons card-icon">${h.image}</span>
                    </div>
                    <p class="card-body" style="color: #f59e0b; font-size: 1.25rem;">${stars}</p>
                </div>
                <div class="card-footer">
                    <p class="card-price">₹${h.price}<span class="card-price-unit">/night</span></p>
                    <button class="card-button">View Deal</button>
                </div>
            `;
            hotelsList.appendChild(card);
        });
    }

    // --- EVENT LISTENERS ---
    if (hotelSearchForm) {
        hotelSearchForm.addEventListener('submit', (e) => {
            e.preventDefault();
            const dest = document.getElementById('destination').value;
            window.showNotification(`Searching hotels in ${dest}...`);
            renderHotels();
        });
    }

    // --- INITIALIZATION ---
    renderHotels();
});