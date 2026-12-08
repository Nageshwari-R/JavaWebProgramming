document.addEventListener('DOMContentLoaded', () => {
  const tripList = document.getElementById('trip-list');
  const destinationSelect = document.getElementById('destination');
  const bookingForm = document.getElementById('booking-form');
  const bookingMessage = document.getElementById('booking-message');
async function loadTrips() {
    if (!tripList || !destinationSelect) {
      return;
    }
   try {
      const response = await fetch('trips.json');
      if (!response.ok) {
        throw new Error('Unable to load travel data.');
      }
      const data = await response.json();
      tripList.innerHTML = data.trips
        .map(
          (trip) => `
            <article class="trip-card">
              <div class="trip-visual">${trip.emoji}</div>
              <div class="trip-info">
                <h3>${trip.name}</h3>
                <div class="trip-meta">
                  <span>${trip.location}</span>
                  <span>${trip.duration}</span>
                </div>
                <div class="trip-price">
                  <span>${trip.tag}</span>
                  <strong>$${trip.price}</strong>
                </div>
              </div>
            </article>
          `,
        )
        .join('');

      destinationSelect.innerHTML = [
        '<option value="">Select a trip</option>',
        ...data.trips.map(
          (trip) => `<option value="${trip.name}">${trip.name} - ${trip.location}</option>`,
        ),
      ].join('');
    } catch (error) {
      tripList.innerHTML = '<p>Travel data could not be loaded.</p>';
      console.error(error);
    }
  }

  if (bookingForm && bookingMessage) {
    bookingForm.addEventListener('submit', (event) => {
      event.preventDefault();

      const name = document.getElementById('name').value.trim();
      const email = document.getElementById('email').value.trim();
      const destination = document.getElementById('destination').value;
      const travelers = document.getElementById('travelers').value;

      if (!name || !email || !destination || !travelers) {
        bookingMessage.textContent = 'Please complete all booking fields.';
        return;
      }

      bookingMessage.textContent = `Thanks ${name}! Your ${travelers}-traveler plan to ${destination} has been submitted. We will email details to ${email}.`;
      bookingForm.reset();
    });
  }

  loadTrips();
});
