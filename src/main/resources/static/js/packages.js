document.addEventListener('DOMContentLoaded', () => {

    // --- DATA ---
    const packagesData = [
        { id: 1, title: "Himalayan Serenity Trek", destination: "Himalayas, India", duration: 8, price: 75000, image: "images/himachal.jpg", description: "Experience the breathtaking beauty of the Himalayas with our guided trek.", includes: ['Flights', 'Hotel', 'Meals', 'Guide'] },
        { id: 2, title: "Romantic Paris Getaway", destination: "Paris, France", duration: 5, price: 120000, image: "images/paris.jpg", description: "Explore the city of love, from the Eiffel Tower to the charming streets of Montmartre.", includes: ['Flights', 'Hotel', 'Tours'] },
        { id: 3, title: "Kerala Backwaters Bliss", destination: "Kerala, India", duration: 7, price: 45000, image: "images/kerela.jpg", description: "Relax and unwind on a traditional houseboat as you cruise through the serene backwaters.", includes: ['Houseboat', 'Meals', 'Transfers'] },
        { id: 4, title: "Golden Triangle Tour", destination: "Delhi, Agra, Jaipur", duration: 6, price: 60000, image: "images/golden_triangle.jpg", description: "Discover India's rich history and culture by visiting these iconic cities.", includes: ['Hotel', 'Meals', 'Sightseeing', 'Guide'] },
        { id: 5, title: "Beaches of Goa", destination: "Goa, India", duration: 4, price: 30000, image: "images/Goa.jpg", description: "Enjoy sun, sand, and sea on the vibrant beaches of Goa. A perfect short escape.", includes: ['Flights', 'Hotel', 'Breakfast'] },
        { id: 6, title: "Enchanting Rajasthan", destination: "Rajasthan, India", duration: 10, price: 95000, image: "images/rajasthan.jpg", description: "Explore the majestic forts, opulent palaces, and vibrant culture of the land of kings.", includes: ['Hotel', 'Meals', 'Sightseeing', 'Transfers'] },
        { id: 7, title: "Tokyo Tech & Tradition", destination: "Tokyo, Japan", duration: 7, price: 150000, image: "images/tokyo.jpg", description: "Experience the fascinating contrast of ancient temples and futuristic skyscrapers.", includes: ['Flights', 'Hotel', 'Metro Pass'] },
        { id: 8, title: "Andaman Island Hopping", destination: "Andaman Islands, India", duration: 8, price: 85000, image: "images/andaman_nicobar.jpg", description: "Dive into crystal clear waters, explore coral reefs, and relax on pristine white-sand beaches.", includes: ['Flights', 'Hotel', 'Ferry', 'Snorkeling'] },
    ];

    // --- ELEMENTS ---
    const packagesGrid = document.getElementById('packages-grid');
    const destinationSearch = document.getElementById('destination-search');
    const durationFilter = document.getElementById('duration-filter');
    const priceFilter = document.getElementById('price-filter');
    const resetFiltersBtn = document.getElementById('reset-filters');
    const noResultsMessage = document.getElementById('no-results');

    // --- FUNCTIONS ---
    function getInclusionIcons(includes) {
        let iconsHtml = '';
        const iconMap = { 'flights': 'fa-plane', 'hotel': 'fa-hotel', 'meals': 'fa-utensils', 'guide': 'fa-user-check', 'tours': 'fa-camera', 'houseboat': 'fa-ship', 'transfers': 'fa-car', 'breakfast': 'fa-mug-saucer', 'metro pass': 'fa-train-subway', 'ferry': 'fa-ferry', 'snorkeling': 'fa-person-swimming', 'sightseeing': 'fa-binoculars' };
        includes.forEach(item => {
            const key = item.toLowerCase();
            const iconClass = iconMap[key] || 'fa-check-circle';
            iconsHtml += `<div class="inclusion-item" title="${item}"><i class="fas ${iconClass}"></i><span>${item}</span></div>`;
        });
        return iconsHtml;
    }

    function renderPackages(packagesToRender) {
        if (!packagesGrid || !noResultsMessage) return;
        packagesGrid.innerHTML = '';
        noResultsMessage.classList.toggle('show', packagesToRender.length === 0);

        packagesToRender.forEach(pkg => {
            const card = document.createElement('div');
            card.className = 'package-card fade-in';
            card.innerHTML = `
                <div class="package-card-image-wrapper">
                    <img src="${pkg.image}" alt="${pkg.title}" class="package-card-image" onerror="this.onerror=null;this.src='https://placehold.co/600x400/cccccc/ffffff?text=Image+Not+Found';">
                    <div class="package-card-duration">${pkg.duration} Days</div>
                </div>
                <div class="package-card-content">
                    <h3 class="package-card-title">${pkg.title}</h3>
                    <p class="package-card-destination"><i class="fas fa-map-marker-alt"></i>${pkg.destination}</p>
                    <p class="package-card-description">${pkg.description}</p>
                    <div class="package-card-divider"></div>
                    <div class="package-card-inclusions">${getInclusionIcons(pkg.includes)}</div>
                    <div class="package-card-footer">
                        <p class="package-card-price">₹${pkg.price.toLocaleString('en-IN')}</p>
                        <button class="package-card-button">View Details</button>
                    </div>
                </div>
            `;
            packagesGrid.appendChild(card);
        });
    }

    function filterPackages() {
        const searchTerm = destinationSearch.value.toLowerCase();
        const durationValue = durationFilter.value;
        const priceValue = priceFilter.value;

        const filteredPackages = packagesData.filter(pkg => {
            const matchesDestination = pkg.title.toLowerCase().includes(searchTerm) || pkg.destination.toLowerCase().includes(searchTerm);
            let matchesDuration = true;
            if (durationValue !== 'all') {
                if (durationValue === 'short') matchesDuration = pkg.duration <= 4;
                else if (durationValue === 'medium') matchesDuration = pkg.duration >= 5 && pkg.duration <= 8;
                else if (durationValue === 'long') matchesDuration = pkg.duration >= 9;
            }
            let matchesPrice = true;
            if (priceValue !== 'all') {
                if (priceValue === 'low') matchesPrice = pkg.price < 50000;
                else if (priceValue === 'mid') matchesPrice = pkg.price >= 50000 && pkg.price <= 100000;
                else if (priceValue === 'high') matchesPrice = pkg.price > 100000;
            }
            return matchesDestination && matchesDuration && matchesPrice;
        });

        renderPackages(filteredPackages);
    }
    
    function resetPackageFilters() {
        if(destinationSearch) destinationSearch.value = '';
        if(durationFilter) durationFilter.value = 'all';
        if(priceFilter) priceFilter.value = 'all';
        filterPackages();
    }

    // --- EVENT LISTENERS ---
    if (destinationSearch) destinationSearch.addEventListener('keyup', filterPackages);
    if (durationFilter) durationFilter.addEventListener('change', filterPackages);
    if (priceFilter) priceFilter.addEventListener('change', filterPackages);
    if (resetFiltersBtn) resetFiltersBtn.addEventListener('click', resetPackageFilters);

    // --- INITIALIZATION ---
    renderPackages(packagesData);
});