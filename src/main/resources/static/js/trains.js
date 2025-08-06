document.addEventListener('DOMContentLoaded', () => {
    // --- DATA ---
    const trainsData = [
        { name: "Rajdhani Express", from: "New Delhi", to: "Mumbai", time: "16:00 - 08:15", price: "2,500", logo: 'train' },
        { name: "Shatabdi Express", from: "New Delhi", to: "Lucknow", time: "06:15 - 12:30", price: "1,200", logo: 'train' },
        { name: "Duronto Express", from: "Mumbai", to: "Kolkata", time: "17:15 - 20:15 (Next Day)", price: "3,200", logo: 'train' },
        { name: "Tejas Express", from: "Lucknow", to: "New Delhi", time: "15:30 - 21:45", price: "1,450", logo: 'train' },
        { name: "Gatimaan Express", from: "Delhi", to: "Agra", time: "08:10 - 09:50", price: "800", logo: 'train' },
        { name: "Vande Bharat", from: "New Delhi", to: "Varanasi", time: "06:00 - 14:00", price: "1,800", logo: 'train' },
    ];

    // --- ELEMENTS ---
    const trainsList = document.getElementById('trains-list');
    const trainSearchForm = document.getElementById('train-search-form');

    // --- FUNCTIONS ---
    function renderTrains(data = trainsData) {
        if (!trainsList) return;
        trainsList.innerHTML = '';
        if (data.length === 0) {
            trainsList.innerHTML = '<p class="section-subtitle">No trains found. Please try another search.</p>';
            return;
        }

        data.forEach(t => {
            const card = document.createElement('div');
            card.className = 'flight-card fade-in'; // Reusing flight card styles
            card.innerHTML = `
                <div class="flight-card-content">
                    <div class="card-header">
                        <div>
                            <p class="card-title">${t.name}</p>
                            <p class="card-subtitle">${t.from} → ${t.to}</p>
                        </div>
                        <span class="material-icons card-icon">${t.logo}</span>
                    </div>
                    <p class="card-body"><strong>Time:</strong> ${t.time}</p>
                </div>
                <div class="card-footer">
                    <p class="card-price">₹${t.price}</p>
                    <button class="card-button">Check Availability</button>
                </div>
            `;
            trainsList.appendChild(card);
        });
    }
    
    // --- EVENT LISTENERS ---
	if (trainSearchForm) {
	    trainSearchForm.addEventListener('submit', (e) => {
	        e.preventDefault(); // This stops the form from submitting in the default way.

	        // The official URL for IRCTC's train search page
	        const irctcTrainUrl = 'https://www.irctc.co.in/nget/train-search';
	        
	        // This line opens the external website in a new tab.
	        window.open(irctcTrainUrl, '_blank');
	    });
	}

    // --- INITIALIZATION ---
    renderTrains();
});