# LMOSystemUIClock

LMOSystemUIClock is the default AOSP clock plugin but with different font styles.

## Build and Installation
- This project is built as part of the AOSP tree with Android.bp/Soong. Add
  `LMOSystemUIClock` to your `PRODUCT_PACKAGES` and build it with
  `m LMOSystemUIClock`.
- For testing, your device's Android version should match the plugin version.
  For example, the `seventeen` branch will support devices running Android 17.
- **Note:** This plugin should be signed with the platform key.
- The Gradle project is provided for development convenience only. Its checked-in
  `system_libs` jars are tied to a specific platform version and must be refreshed
  when rebasing the plugin.

## License
This project is licensed under the Apache License 2.0.
```
  SPDX-FileCopyrightText: 2024-2026 The LibreMobileOS Foundation
  SPDX-License-Identifier: Apache-2.0
```

The fonts used in this project are licensed under the [Open Font License](https://openfontlicense.org/open-font-license-official-text).

## Contributing
Contributions are welcome! Feel free to submit your patches in our [Gerrit](https://gerrit.libremobileos.com).

