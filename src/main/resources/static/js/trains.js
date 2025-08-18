document.addEventListener('DOMContentLoaded', () => {
  
    const trainsData = [
        { name: "Rajdhani Express", from: "New Delhi", to: "Mumbai", time: "16:00 - 08:15", price: "2,500", logo: 'train' },
        { name: "Shatabdi Express", from: "New Delhi", to: "Lucknow", time: "06:15 - 12:30", price: "1,200", logo: 'train' },
        { name: "Duronto Express", from: "Mumbai", to: "Kolkata", time: "17:15 - 20:15 (Next Day)", price: "3,200", logo: 'train' },
        { name: "Tejas Express", from: "Lucknow", to: "New Delhi", time: "15:30 - 21:45", price: "1,450", logo: 'train' },
        { name: "Gatimaan Express", from: "Delhi", to: "Agra", time: "08:10 - 09:50", price: "800", logo: 'train' },
        { name: "Vande Bharat", from: "New Delhi", to: "Varanasi", time: "06:00 - 14:00", price: "1,800", logo: 'train' },
    ];

   
    const trainsList = document.getElementById('trains-list');
    const trainSearchForm = document.getElementById('train-search-form');

  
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
				                <a href="/trains/booking" class="card-button">Check Availability</a>
				            </div>
            `;
            trainsList.appendChild(card);
        });
    }
    
  
	if (trainSearchForm) {
	    trainSearchForm.addEventListener('submit', (e) => {
	        e.preventDefault(); 
	        const irctcTrainUrl = 'https://www.irctc.co.in/nget/train-search';
	        window.open(irctcTrainUrl, '_blank');
	    });
	}

 
    renderTrains();
});