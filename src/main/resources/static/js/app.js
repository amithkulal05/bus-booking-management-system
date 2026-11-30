
const API = '/api/v1/bus-bookings';

const modal = new bootstrap.Modal(
    document.getElementById('bookingModal')
);

const $ = id => document.getElementById(id);

function message(text, type = 'success') {
    $('message').innerHTML = `
        <div class="alert alert-${type} alert-dismissible fade show">
            ${text}
            <button class="btn-close" data-bs-dismiss="alert"></button>
        </div>`;
}

function esc(value) {
    return String(value ?? '').replace(/[&<>"']/g, c => ({
        '&': '&amp;',
        '<': '&lt;',
        '>': '&gt;',
        '"': '&quot;',
        "'": '&#39;'
    })[c]);
}

async function request(url, options = {}) {
    const res = await fetch(url, {
        headers: { 'Content-Type': 'application/json' },
        ...options
    });

    if (res.status === 204) return null;

    const data = await res.json().catch(() => ({}));

    if (!res.ok) {
        throw new Error(data.error || data.message || `Request failed (${res.status})`);
    }

    return data;
}

// Load and display bookings
async function load(url = API) {
    try {
        const rows = await request(url);

        if (!Array.isArray(rows)) {
            throw new Error('Invalid booking data received from server.');
        }

        $('bookingRows').innerHTML = rows.length
            ? rows.map(b => `
                <tr>
                    <td>${b.bookingId}</td>
                    <td>${esc(b.passengerName)}</td>
                    <td>${esc(b.busNumber)}</td>
                    <td>${esc(b.source)} → ${esc(b.destination)}</td>
                    <td>${b.travelDate}</td>
                    <td>${b.seatNumber}</td>
                    <td>₹${Number(b.ticketFare).toFixed(2)}</td>
                    <td>
                        <button class="btn btn-sm btn-warning"
                            onclick="editBooking(${b.bookingId})">Edit</button>
                        <button class="btn btn-sm btn-danger"
                            onclick="cancelBooking(${b.bookingId})">Cancel</button>
                    </td>
                </tr>
            `).join('')
            : `<tr>
                <td colspan="8" class="text-center p-4">No bookings found</td>
               </tr>`;

    } catch (e) {
        message(e.message, 'danger');
    }
}

// Clear booking form
function clearForm() {
    $('bookingForm').reset();
    $('bookingId').value = '';
    $('modalTitle').textContent = 'Add Booking';
    $('travelDate').min = new Date().toISOString().slice(0, 10);
}

// Open add booking modal
$('newBooking').onclick = () => {
    clearForm();
    modal.show();
};

// Save or update booking
$('bookingForm').onsubmit = async e => {
    e.preventDefault();

    const id = $('bookingId').value;

    const payload = {
        passengerName: $('passengerName').value.trim(),
        busNumber: $('busNumber').value.trim(),
        source: $('source').value.trim(),
        destination: $('destination').value.trim(),
        travelDate: $('travelDate').value,
        seatNumber: Number($('seatNumber').value),
        ticketFare: Number($('ticketFare').value)
    };

    if (payload.source.toLowerCase() === payload.destination.toLowerCase()) {
        return message('Source and destination must be different.', 'danger');
    }

    try {
        await request(id ? `${API}/${id}` : API, {
            method: id ? 'PUT' : 'POST',
            body: JSON.stringify(payload)
        });

        modal.hide();
        message(id ? 'Booking updated successfully.' : 'Booking created successfully.');
        load();

    } catch (err) {
        message(err.message, 'danger');
    }
};

// Edit booking
window.editBooking = async id => {
    try {
        const b = await request(`${API}/${id}`);

        $('bookingId').value = b.bookingId;

        for (const key of [
            'passengerName', 'busNumber', 'source',
            'destination', 'travelDate', 'seatNumber', 'ticketFare'
        ]) {
            $(key).value = b[key];
        }

        $('modalTitle').textContent = 'Edit Booking';
        $('travelDate').min = new Date().toISOString().slice(0, 10);

        modal.show();

    } catch (e) {
        message(e.message, 'danger');
    }
};

// Cancel booking
window.cancelBooking = async id => {
    if (!confirm('Cancel this booking?')) return;

    try {
        await request(`${API}/${id}`, { method: 'DELETE' });

        message('Booking cancelled.');
        load();

    } catch (e) {
        message(e.message, 'danger');
    }
};

// Route report
$('routeReport').onclick = () => {
    const s = $('rSource').value.trim();
    const d = $('rDest').value.trim();

    if (!s || !d) {
        return message('Enter both source and destination.', 'warning');
    }

    load(`${API}/reports/route?source=${encodeURIComponent(s)}&dest=${encodeURIComponent(d)}`);
};

// Date report
$('dateReport').onclick = () => {
    const d = $('rDate').value;

    if (!d) return message('Choose a travel date.', 'warning');

    load(`${API}/reports/date?travelDate=${d}`);
};

// Passenger report
$('passengerReport').onclick = () => {
    const n = $('rPassenger').value.trim();

    if (!n) return message('Enter passenger name.', 'warning');

    load(`${API}/reports/passenger?passengerName=${encodeURIComponent(n)}`);
};

// Show all bookings
$('showAll').onclick = () => load();

// Automatically load bookings when website opens
load();
