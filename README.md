# Nea Energy — Android installable app prototype

This is an installable Progressive Web App (PWA) designed for Android Chrome.

## Install on Android
1. Put these files on an HTTPS host (for example, a private Vercel deployment).
2. Open the deployed URL in Chrome on your Android phone.
3. Tap Chrome's menu (⋮) → **Install app** or **Add to Home screen**.
4. Launch it from your home screen.

## Included
- Green EV wallet home screen inspired by the supplied reference.
- Nearby Stations card omitted, as requested.
- Wallet balance and manual wallet loading.
- Manual charging records with a default tariff of **Rs. 18 per kWh**.
- Hidden Accountant Mode and Admin Access in the top-right three-dot menu.
- Separate PINs configured in Settings.
- Accountant Mode is view-only in the interface.
- Admin can change the tariff.
- Local data persistence and JSON backup export.

## Important limitations
- This is a local prototype, not connected to a real EV charger, payment gateway, QR backend, or cloud database.
- “Start Charging” currently records a manually entered tag ID and kWh; it does not activate a physical charger.
- Data is stored in this browser on this phone. Clearing browser data can erase it; use Export charging data for backups.
- PIN protection here is a prototype convenience, not production-grade security. Before real accountant/admin use, add server-side authentication and database permissions.
- Wallet loads are manual demo entries, not real payments.


## Splash screen
On launch, the app displays a full-screen Nea Energy green splash with the white two-line wordmark and rotating loading ring, modeled on the supplied video.

- Individual Charge Details screen with transaction ID, energy, rate, total, and meter/time fields (unavailable manual-entry fields show a dash or Not recorded).

- Session entry now captures start/stop meter readings and start/end times; kWh is calculated from meter readings when both are provided, and session duration is calculated automatically.

- Charging date, start time, and end time are editable for every new session. The selected date/time is shown in history and Charge Details; overnight sessions are supported.


## Admin record management
Admin Mode includes Manage Charging Records. The administrator can edit transaction ID, tag, charging date, start/end times, meter readings, kWh, and per-session rate, or delete a record. Totals recalculate as kWh × rate. Wallet balance adjusts by the difference when editing and is refunded when deleting. Accountant Mode remains read-only.
