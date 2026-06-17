document.addEventListener("DOMContentLoaded", () => {
    document.body.insertAdjacentHTML('afterbegin', `
        <nav class="navbar navbar-expand-lg bg-body-tertiary mb-3">
            <div class="container">
                <a class="navbar-brand" href="index.html">
                    <i class="fa-solid fa-hand-fist brand-mark"></i> UFC Events
                </a>
                <button class="navbar-toggler" type="button" data-bs-toggle="collapse"
                    data-bs-target="#navbarSupportedContent" aria-controls="navbarSupportedContent" aria-expanded="false"
                    aria-label="Toggle navigation">
                    <span class="navbar-toggler-icon"></span>
                </button>
                <div class="collapse navbar-collapse" id="navbarSupportedContent">
                    <ul class="navbar-nav me-auto mb-2 mb-lg-0">
                        <li class="nav-item">
                            <a class="nav-link" href="index.html">
                                <i class="fa-solid fa-house"></i> Početna
                            </a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="eventi.html">
                                <i class="fa-solid fa-calendar-days"></i> Eventi
                            </a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="lokacije.html">
                                <i class="fa-solid fa-location-dot"></i> Lokacije
                            </a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="karte.html">
                                <i class="fa-solid fa-ticket"></i> Karte
                            </a>
                        </li>
                    </ul>
                </div>
            </div>
        </nav>
    `)
})

const bootstrapClasses = {
    popup: 'card',
    cancelButton: 'btn btn-danger',
    denyButton: 'btn btn-secondary',
    confirmButton: 'btn btn-primary'
}

function showLoading() {
    Swal.fire({
        title: 'Podaci se učitavaju',
        text: 'Molimo sačekajte dok dopremimo najsvežije podatke.',
        allowOutsideClick: false,
        customClass: bootstrapClasses,
        didOpen: () => {
            Swal.showLoading();
        }
    });
}

function showConfirm(msg, callback) {
    Swal.fire({
        title: msg,
        showCancelButton: true,
        confirmButtonText: 'Da, želim',
        cancelButtonText: 'Ne, odustani',
        icon: "question",
        customClass: bootstrapClasses
    }).then(result => {
        if (result.isConfirmed) {
            Promise.resolve(callback())
                .then(showSuccess => {
                    if (showSuccess !== false) {
                        Swal.fire({
                            title: "Uspešno izvršeno",
                            confirmButtonText: 'Uredu',
                            icon: "success",
                            customClass: bootstrapClasses
                        })
                    }
                })
                .catch(error => {
                    Swal.fire({
                        title: "Greška",
                        text: error.message,
                        confirmButtonText: 'Uredu',
                        icon: "error",
                        customClass: bootstrapClasses
                    })
                })
        }
    })
}

function reserveTicket(eventId) {
    showConfirm(`Rezervisi kartu za event ${eventId}?`, () => {
        return sendData('/api/ticket', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({
                event: {
                    eventId: eventId
                }
            })
        }).then(() => {
            window.location.href = '/karte.html'
            return false
        })
    })
}

async function sendData(url, options = {}) {
    const rsp = await fetch(url, options)

    if (!rsp.ok) {
        throw new Error(`Server je vratio status ${rsp.status}.`)
    }

    if (rsp.status === 204) {
        return null
    }

    return await rsp.json()
}

function formatDateTime(value) {
    return new Date(value).toLocaleString('sr-RS', {
        dateStyle: 'medium',
        timeStyle: 'short'
    })
}

async function retrieveData(url, callback) {
    showLoading()
    try {
        const rsp = await fetch(url)

        if (!rsp.ok) {
            throw new Error(`Server je vratio status ${rsp.status}.`)
        }

        const data = await rsp.json()
        callback(data)
        Swal.close()
    } catch (error) {
        Swal.fire({
            title: 'Greška pri učitavanju',
            text: error.message,
            confirmButtonText: 'Uredu',
            icon: 'error',
            customClass: bootstrapClasses
        })
    }
}
