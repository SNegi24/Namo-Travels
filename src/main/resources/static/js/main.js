document.addEventListener('DOMContentLoaded', () => {

    // --- DATA ---
    const flightsData = [
        { airline: "IndiGo", from: "Mumbai", to: "Delhi", time: "06:00 - 08:10", price: "4,500", logo: 'flight' },
        { airline: "Air India", from: "Mumbai", to: "Delhi", time: "09:30 - 11:45", price: "5,200", logo: 'flight' },
        { airline: "SpiceJet", from: "Mumbai", to: "Delhi", time: "14:00 - 16:15", price: "4,800", logo: 'flight' },
        { airline: "Vistara", from: "Bangalore", to: "Goa", time: "11:00 - 12:00", price: "3,800", logo: 'flight' },
        { airline: "AirAsia", from: "Delhi", to: "Kolkata", time: "05:45 - 07:50", price: "5,100", logo: 'flight' },
        { airline: "GoFirst", from: "Chennai", to: "Mumbai", time: "18:00 - 19:50", price: "4,200", logo: 'flight' },
    ];

    // --- ELEMENTS ---
    const mobileMenuButton = document.getElementById('mobile-menu-button');
    const mobileMenu = document.getElementById('mobile-menu');
    const notification = document.getElementById('notification');
    const notificationMessage = document.getElementById('notification-message');
    const homeFlightSearchForm = document.getElementById('home-flight-search-form');
    const navLinks = document.querySelectorAll('.nav-link');
    const flightsList = document.getElementById('flights-list'); // Get the flights list container

    // --- FUNCTIONS ---

    /**
     * Shows a custom notification message.
     * @param {string} message The message to display.
     */
    function showNotification(message) {
        if (!notification || !notificationMessage) return;
        notificationMessage.textContent = message;
        notification.classList.add('show');
        
        setTimeout(() => {
            notification.classList.remove('show');
        }, 3000);
    }

    /**
     * Sets the active state for the current page's navigation link.
     */
    function setActiveNavLink() {
        const currentPage = window.location.pathname.split('/').pop();
        if (currentPage === '' || currentPage === 'index.html') {
            document.querySelector('.nav-link[href="index.html"]').classList.add('active');
        } else {
            navLinks.forEach(link => {
                if (link.getAttribute('href') === currentPage) {
                    link.classList.add('active');
                } else {
                    link.classList.remove('active');
                }
            });
        }
    }
    
    /**
     * Sets initial dates for date input fields.
     */
    function setInitialDates() {
        const today = new Date().toISOString().split('T')[0];
        const tomorrow = new Date();
        tomorrow.setDate(tomorrow.getDate() + 1);
        const tomorrowStr = tomorrow.toISOString().split('T')[0];

        const dateFields = {
            'home-departure': today, 'departure-date': today,
            'checkin': today, 'checkout': tomorrowStr, 'journey-date': today
        };

        for (const [id, date] of Object.entries(dateFields)) {
            const field = document.getElementById(id);
            if (field) {
                field.value = date;
                field.setAttribute('min', today);
            }
        }
    }
    
    /**
     * Renders flight cards into the DOM.
     */
    function renderFlights(data = flightsData) {
        if (!flightsList) return;
        flightsList.innerHTML = '';
        if (data.length === 0) {
            flightsList.innerHTML = '<p class="section-subtitle">No flights found. Please try another search.</p>';
            return;
        }

        data.forEach(f => {
            const card = document.createElement('div');
            card.className = 'flight-card fade-in';
            card.innerHTML = `
                <div class="flight-card-content">
                    <div class="card-header">
                        <div>
                            <p class="card-title">${f.airline}</p>
                            <p class="card-subtitle">${f.from} → ${f.to}</p>
                        </div>
                        <span class="material-icons card-icon">${f.logo}</span>
                    </div>
                    <p class="card-body"><strong>Time:</strong> ${f.time}</p>
                </div>
                <div class="card-footer">
                    <p class="card-price">₹${f.price}</p>
                    <button class="card-button">Book Now</button>
                </div>
            `;
            flightsList.appendChild(card);
        });
    }

    // --- EVENT LISTENERS ---

    if (mobileMenuButton) {
        mobileMenuButton.addEventListener('click', () => {
            mobileMenu.classList.toggle('show');
        });
    }
    
	if(homeFlightSearchForm) {
	    homeFlightSearchForm.addEventListener('submit', (e) => {
	        e.preventDefault(); // This stops the form from submitting in the default way.
	        
	        // This line opens the external website in a new tab.
	        window.open('https://www.air.irctc.co.in/', '_blank');
	    });
	}

    // --- INITIALIZATION ---
    setInitialDates();
    setActiveNavLink();
    renderFlights(); // Initial render of flights on page load
    
    window.showNotification = showNotification;
});