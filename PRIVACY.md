# StelNet ML — Privacy Policy

StelNet ML is built around on-device execution. This policy explains what data the app handles and where it goes.

## Data processed on your device

- **Model inputs**: text, images, or audio you submit to a task
- **Model outputs**: generated responses produced locally
- **Model files**: downloaded weights stored in app-private storage
- **Preferences**: selected model, theme, and UI settings

None of the above is sent to StelNet infrastructure by default.

## Optional analytics

You may opt in to aggregated, anonymized usage analytics from the Settings screen. When enabled, only non-personal metrics are transmitted: model family, task type, latency buckets, and crash signals. No prompt text, images, or audio leaves the device.

## Downloaded models

Model weights are fetched from Hugging Face or your own import source. Network requests for downloads are direct between your device and the model host. StelNet does not intercept or log download traffic.

## Data retention

All on-device data remains under your control. Clearing app data or uninstalling removes stored models, import records, and preferences.

## Children’s privacy

StelNet ML is not directed to children under 13. We do not knowingly collect data from children.

## Changes

Material changes to this policy will be announced in-app and on GitHub releases.

## Contact

Privacy inquiries: privacy@stelnet.ml
