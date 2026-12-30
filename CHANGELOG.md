# [1.4.0-dev.1](https://github.com/Valenced/valenced-manager/compare/v1.3.0...v1.4.0-dev.1) (2026-12-30)


### Features

* run installs in a foreground service with progress notifications ([47aac24](https://github.com/Valenced/valenced-manager/commit/47aac240a8ad6439da552829b695079ac3a35a4d))

# [1.3.0](https://github.com/Valenced/valenced-manager/compare/v1.2.0...v1.3.0) (2026-12-26)


### Features

* update Reseam SDK to 1.7.0 ([97cdb16](https://github.com/Valenced/valenced-manager/commit/97cdb165d34301ca5cb985072dd9ef548bd4606f))

# [1.2.0](https://github.com/Valenced/valenced-manager/compare/v1.1.2...v1.2.0) (2026-12-18)


### Features

* update Reseam SDK to 1.6.0 ([978395f](https://github.com/Valenced/valenced-manager/commit/978395f762c256cbe52989dfb9c262064311b7c6))

## [1.1.2](https://github.com/Valenced/valenced-manager/compare/v1.1.1...v1.1.2) (2026-11-03)


### Bug Fixes

* handle Shizuku install warnings and permission wait ([1dcd161](https://github.com/Valenced/valenced-manager/commit/1dcd161ccd0c0b76864b00704bfd6190db166869))

## [1.1.1](https://github.com/Valenced/valenced-manager/compare/v1.1.0...v1.1.1) (2026-10-27)


### Bug Fixes

* keep patching files in internal storage ([0147ee3](https://github.com/Valenced/valenced-manager/commit/0147ee3608074d606b79c965e200072f4463494c))
* set TMPDIR so patching works below Android 13 ([bbccd28](https://github.com/Valenced/valenced-manager/commit/bbccd28d313c2db62d7faf4dfc387448077c5607))

# [1.1.0](https://github.com/Valenced/valenced-manager/compare/v1.0.2...v1.1.0) (2026-10-25)


### Bug Fixes

* change brand color and icon size ([56e37dd](https://github.com/Valenced/valenced-manager/commit/56e37ddc8b98dbd34d0330aef6c087c8256a3318))
* update mirrors ([e907d6a](https://github.com/Valenced/valenced-manager/commit/e907d6a1d4e461a20bd8f70b9ce1c821ed15d732))


### Features

* allow specifying custom patch bundle ([621b3fd](https://github.com/Valenced/valenced-manager/commit/621b3fd97fd4c88b749ea07bd8973b70c98d0c53))
* download external patch bundles from main repo instead ([41151af](https://github.com/Valenced/valenced-manager/commit/41151af204abe943d9e9bf341297525d2fb1d3b1))

## [1.0.2](https://github.com/Valenced/valenced-manager/compare/v1.0.1...v1.0.2) (2026-10-25)


### Bug Fixes

* use engine 0.30.1, whose stripped native libraries shrink the APK ([daf3b2b](https://github.com/Valenced/valenced-manager/commit/daf3b2bacf0cb1e30acad33c4c228bae9b2fd2fe))

## [1.0.1](https://github.com/Valenced/valenced-manager/compare/v1.0.0...v1.0.1) (2026-10-25)


### Bug Fixes

* stage only the current bundle into the app's assets ([7822f4e](https://github.com/Valenced/valenced-manager/commit/7822f4e6709c2e1a72358ccd1ff64e53bcc45e46))

# 1.0.0 (2026-10-25)


### Bug Fixes

* `fillVoid` when replacing AndroidManifest.xml in base apk ([c623d1d](https://github.com/Valenced/valenced-manager/commit/c623d1d174b922e27c1b9d90d95ceff95a48bb3f))
* actually increment resource index ([980811d](https://github.com/Valenced/valenced-manager/commit/980811d4107acf425d689b3f0b831e58d064b1a4))
* App version comparison for updates ([b2a5122](https://github.com/Valenced/valenced-manager/commit/b2a51228b41d349e5b973557232624d2e1547895))
* Appearance tab causing crashes ([bdff280](https://github.com/Valenced/valenced-manager/commit/bdff280e29a6cb316ac8ad936621281c8c1f8c18))
* correct session handling for split package ([8deea0f](https://github.com/Valenced/valenced-manager/commit/8deea0fed3fa6b53ac5db236404052367e4dc960))
* Correct version code parsing and update dialog comparison ([e6be2f5](https://github.com/Valenced/valenced-manager/commit/e6be2f501820ae9cc3663a4cfaf4ac7e125dcc01))
* Display correct group status in between steps ([706a547](https://github.com/Valenced/valenced-manager/commit/706a547f65e9e72f13cf56a8e0102db6617b4b9a))
* Don't cache canceled partial downloads ([b0a637d](https://github.com/Valenced/valenced-manager/commit/b0a637d7f6987fa4549ebcd2df67b603ce0b2641)), closes [#21](https://github.com/Valenced/valenced-manager/issues/21)
* Don't remove "unnecessary" prefix handling ([7266bf5](https://github.com/Valenced/valenced-manager/commit/7266bf5b7e5c7d642a7d79fc1f8ebc111b34d8cc))
* downgrade lspatch & add proguard rules ([#69](https://github.com/Valenced/valenced-manager/issues/69)) ([4909003](https://github.com/Valenced/valenced-manager/commit/4909003439b4cc86b15c338c641528d3cce9a81a))
* **download:** Handle app update download failures ([03b614d](https://github.com/Valenced/valenced-manager/commit/03b614da5b05daecb0ff0ff39141931523f40f06))
* **DownloadManager:** Don't cache incomplete downloads ([0b3890b](https://github.com/Valenced/valenced-manager/commit/0b3890b691d8d9e82e068ca4452526d0e4159a3a))
* **DownloadManager:** Replace system DownloadManager with Ktor ([0ffe251](https://github.com/Valenced/valenced-manager/commit/0ffe2516fe175a2028e5fc302f4c5eb04f82d722))
* **DownloadManager:** Replace system DownloadManager with Ktor ([#48](https://github.com/Valenced/valenced-manager/issues/48)) ([bd1faca](https://github.com/Valenced/valenced-manager/commit/bd1faca774215f23af044e0e492f4986803effe1))
* Fix download link ([2ab4e50](https://github.com/Valenced/valenced-manager/commit/2ab4e501632683ea6995c41fff419180999935c1))
* fix maisy's username ([b35908e](https://github.com/Valenced/valenced-manager/commit/b35908eb4441404cf6ccf5c498ddc9de0eb64267))
* hack for red patched icon ([f9ae0ba](https://github.com/Valenced/valenced-manager/commit/f9ae0ba7051b53b172a535e938c876286834c6d4))
* handle missing icon files due to resource shrinking ([afedc0b](https://github.com/Valenced/valenced-manager/commit/afedc0b43a3b09c49f8eddb7915715e69b91d173))
* Incorrect xposed module cache path ([4c7324b](https://github.com/Valenced/valenced-manager/commit/4c7324bc2cdf88a6d829cf7cfe1082829dcc3b11))
* **InstallStep/Shizuku:** Installation method fallback ([#37](https://github.com/Valenced/valenced-manager/issues/37)) ([422ae0a](https://github.com/Valenced/valenced-manager/commit/422ae0aeb6814f8db67e77480b30de7fb54cd4bb))
* Invalid updater URLs ([4d01c52](https://github.com/Valenced/valenced-manager/commit/4d01c52a21922dc0897cb76917139a9c1bc59e2f))
* migrate to new update tracker ([#6](https://github.com/Valenced/valenced-manager/issues/6)) ([35eafd1](https://github.com/Valenced/valenced-manager/commit/35eafd120787139d1673254dc713aa097f8ea566))
* only show launch button if install is successful ([#63](https://github.com/Valenced/valenced-manager/issues/63)) ([b302f93](https://github.com/Valenced/valenced-manager/commit/b302f93e3ea643f83c5f6426017b1a9976998a67)), closes [#35](https://github.com/Valenced/valenced-manager/issues/35)
* pad installer steps per group ([961af3c](https://github.com/Valenced/valenced-manager/commit/961af3c17e98c9ee0a9f78671f76127d90424337))
* Parse update download URL from API response ([d9b6916](https://github.com/Valenced/valenced-manager/commit/d9b6916a52f72a3bd27fcfb0ca5787fdc084fdc3))
* **README:** imgshield link ([#2](https://github.com/Valenced/valenced-manager/issues/2)) ([6266d65](https://github.com/Valenced/valenced-manager/commit/6266d65f1a08cf9201195c0310567a72cd9cf079))
* Remove unnecessary prefix handling ([f226621](https://github.com/Valenced/valenced-manager/commit/f22662196d3be971d1c46853fdcb165d2158213a))
* replace Ktor CIO engine with OkHttp ([#71](https://github.com/Valenced/valenced-manager/issues/71)) ([bb4617c](https://github.com/Valenced/valenced-manager/commit/bb4617c285061f10a07c7d46d6196f38eda1c74b))
* request Shizuku permissions only when necessary ([#64](https://github.com/Valenced/valenced-manager/issues/64)) ([cc449da](https://github.com/Valenced/valenced-manager/commit/cc449da39d02eb9cfc91adb6bdd17230fa5390cd))
* Switch to JingMatrix/LSPatch to fix patching on Android 15 ([#10](https://github.com/Valenced/valenced-manager/issues/10)) ([343a91d](https://github.com/Valenced/valenced-manager/commit/343a91d83c3e394c3cd6e396de5d4a33a5ae3dbe))
* **ui:** discord link on about screen ([#4](https://github.com/Valenced/valenced-manager/issues/4)) ([8cbe4ca](https://github.com/Valenced/valenced-manager/commit/8cbe4ca6e37dbc1faef4d1f4a6b414ebffe2dc42))
* update strings casing ([#50](https://github.com/Valenced/valenced-manager/issues/50)) ([2a3da1b](https://github.com/Valenced/valenced-manager/commit/2a3da1bf6801d1d1a14376c5915d0f421b19f3ca))


### Features

* Add battery optimization request dialog ([9897c4e](https://github.com/Valenced/valenced-manager/commit/9897c4e970c4be6f3a7a7804dfece30d01abdcaa))
* add installer selection UI ([8e484a8](https://github.com/Valenced/valenced-manager/commit/8e484a8e969b3e68da3b033122a36f856d2ac2f9))
* Add progress tracking to update download ([75602c1](https://github.com/Valenced/valenced-manager/commit/75602c1b4a7e2dc41d6a944f9aab0a352d318baa))
* add shizuku dependencies ([42acb6a](https://github.com/Valenced/valenced-manager/commit/42acb6a534a39553ea188f70d5b793c207550efb))
* Cleanup about page and remove previous team members ([39ee2c6](https://github.com/Valenced/valenced-manager/commit/39ee2c654c62b63045d918cf7ffddcee55f6614f))
* downgrade shizuku and finish installer ([8ede0cd](https://github.com/Valenced/valenced-manager/commit/8ede0cdc861fa7883f4f3872168ab45155002b21))
* Download from Revenge ([8ec0ca7](https://github.com/Valenced/valenced-manager/commit/8ec0ca729826c720c2733f02b1160465fb2259ae))
* Download updates from Revenge ([9901299](https://github.com/Valenced/valenced-manager/commit/9901299a16d5901f4681dc70cd0ee375bfc1874c))
* **DownloadManager:** properly handle downloading ([#66](https://github.com/Valenced/valenced-manager/issues/66)) ([d65cd45](https://github.com/Valenced/valenced-manager/commit/d65cd45a829c1b136ea704840de70deb5b64419a))
* enable release optimizations ([#67](https://github.com/Valenced/valenced-manager/issues/67)) ([ed9fb6e](https://github.com/Valenced/valenced-manager/commit/ed9fb6e80535d2c73eea6d112f7366debe595fc3))
* Implement automatic mirror switching and fix handling of stalled downloads ([#14](https://github.com/Valenced/valenced-manager/issues/14)) ([9921793](https://github.com/Valenced/valenced-manager/commit/992179349641e96fc383650767b196557767ea22))
* install the Discord version the bundle is pinned to ([bc601e2](https://github.com/Valenced/valenced-manager/commit/bc601e2accb88b9eb518d91acd5499223ed4d01d))
* patch Discord with the Reseam engine ([dfcd532](https://github.com/Valenced/valenced-manager/commit/dfcd5324b9002a93c87b6f20605ed6888100162a))
* Rebrand to Revenge ([bdc40e9](https://github.com/Valenced/valenced-manager/commit/bdc40e9db5de7e5b272727cbad7ff3f3c5b17ac3))
* Rebrand to Revenge ([#7](https://github.com/Valenced/valenced-manager/issues/7)) ([eb13258](https://github.com/Valenced/valenced-manager/commit/eb1325834acc8129d3b61e4ef9ab4cfd7c665f3f))
* rebrand to Valenced ([74745fe](https://github.com/Valenced/valenced-manager/commit/74745fe8cad5aa7dc02e1b8b1a5bf44c1b80431e))
* shizuku binding and permission handling ([493ec80](https://github.com/Valenced/valenced-manager/commit/493ec80eccff65816c6f7c17d5027a1ff2fd9d7f))
* shizuku installer ([#55](https://github.com/Valenced/valenced-manager/issues/55)) ([c60414b](https://github.com/Valenced/valenced-manager/commit/c60414bb1e7254a0f64b43d8aedbdeb380d98a73))
* shizuku user service ([3f2b18f](https://github.com/Valenced/valenced-manager/commit/3f2b18f52de8c8552408311091845e9248fdf276))
* Temporarily use DEFAULT if SHIZUKU permissions are not granted ([#15](https://github.com/Valenced/valenced-manager/issues/15)) ([f784bf6](https://github.com/Valenced/valenced-manager/commit/f784bf622d764c2c9e43d0ab20ef3b7c83de13c1))
* update about screen links ([59c36c2](https://github.com/Valenced/valenced-manager/commit/59c36c288fbcb1144067b150644e7b511180995b))
* Update mirror list, and fallback to default on invalid selection ([bb31a90](https://github.com/Valenced/valenced-manager/commit/bb31a90c714eff84e163ca336d9ee23eea80252c))

## [1.3.2](https://github.com/revenge-mod/revenge-manager/compare/v1.3.1...v1.3.2) (2026-10-24)


### Bug Fixes

* replace Ktor CIO engine with OkHttp ([#71](https://github.com/revenge-mod/revenge-manager/issues/71)) ([bb4617c](https://github.com/revenge-mod/revenge-manager/commit/bb4617c285061f10a07c7d46d6196f38eda1c74b))

## [1.3.1](https://github.com/revenge-mod/revenge-manager/compare/v1.3.0...v1.3.1) (2026-10-23)


### Bug Fixes

* handle missing icon files due to resource shrinking ([afedc0b](https://github.com/revenge-mod/revenge-manager/commit/afedc0b43a3b09c49f8eddb7915715e69b91d173))

# [1.3.0](https://github.com/revenge-mod/revenge-manager/compare/v1.2.0...v1.3.0) (2026-01-12)


### Bug Fixes

* **download:** Handle app update download failures ([03b614d](https://github.com/revenge-mod/revenge-manager/commit/03b614da5b05daecb0ff0ff39141931523f40f06))
* **DownloadManager:** Don't cache incomplete downloads ([0b3890b](https://github.com/revenge-mod/revenge-manager/commit/0b3890b691d8d9e82e068ca4452526d0e4159a3a))
* **DownloadManager:** Replace system DownloadManager with Ktor ([0ffe251](https://github.com/revenge-mod/revenge-manager/commit/0ffe2516fe175a2028e5fc302f4c5eb04f82d722))
* **DownloadManager:** Replace system DownloadManager with Ktor ([#48](https://github.com/revenge-mod/revenge-manager/issues/48)) ([bd1faca](https://github.com/revenge-mod/revenge-manager/commit/bd1faca774215f23af044e0e492f4986803effe1))
* **InstallStep/Shizuku:** Installation method fallback ([#37](https://github.com/revenge-mod/revenge-manager/issues/37)) ([422ae0a](https://github.com/revenge-mod/revenge-manager/commit/422ae0aeb6814f8db67e77480b30de7fb54cd4bb))
* update strings casing ([#50](https://github.com/revenge-mod/revenge-manager/issues/50)) ([2a3da1b](https://github.com/revenge-mod/revenge-manager/commit/2a3da1bf6801d1d1a14376c5915d0f421b19f3ca))


### Features

* Add battery optimization request dialog ([9897c4e](https://github.com/revenge-mod/revenge-manager/commit/9897c4e970c4be6f3a7a7804dfece30d01abdcaa))

# [1.3.0-dev.1](https://github.com/revenge-mod/revenge-manager/compare/v1.2.1-dev.1...v1.3.0-dev.1) (2026-01-12)


### Bug Fixes

* **download:** Handle app update download failures ([03b614d](https://github.com/revenge-mod/revenge-manager/commit/03b614da5b05daecb0ff0ff39141931523f40f06))
* **DownloadManager:** Don't cache incomplete downloads ([0b3890b](https://github.com/revenge-mod/revenge-manager/commit/0b3890b691d8d9e82e068ca4452526d0e4159a3a))
* **DownloadManager:** Replace system DownloadManager with Ktor ([0ffe251](https://github.com/revenge-mod/revenge-manager/commit/0ffe2516fe175a2028e5fc302f4c5eb04f82d722))
* **DownloadManager:** Replace system DownloadManager with Ktor ([#48](https://github.com/revenge-mod/revenge-manager/issues/48)) ([bd1faca](https://github.com/revenge-mod/revenge-manager/commit/bd1faca774215f23af044e0e492f4986803effe1))


### Features

* Add battery optimization request dialog ([9897c4e](https://github.com/revenge-mod/revenge-manager/commit/9897c4e970c4be6f3a7a7804dfece30d01abdcaa))

## [1.2.1-dev.1](https://github.com/revenge-mod/revenge-manager/compare/v1.2.0...v1.2.1-dev.1) (2025-10-07)


### Bug Fixes

* **InstallStep/Shizuku:** Installation method fallback ([#37](https://github.com/revenge-mod/revenge-manager/issues/37)) ([422ae0a](https://github.com/revenge-mod/revenge-manager/commit/422ae0aeb6814f8db67e77480b30de7fb54cd4bb))

# [1.2.0](https://github.com/revenge-mod/revenge-manager/compare/v1.1.0...v1.2.0) (2025-03-17)


### Bug Fixes

* `fillVoid` when replacing AndroidManifest.xml in base apk ([c623d1d](https://github.com/revenge-mod/revenge-manager/commit/c623d1d174b922e27c1b9d90d95ceff95a48bb3f))
* App version comparison for updates ([b2a5122](https://github.com/revenge-mod/revenge-manager/commit/b2a51228b41d349e5b973557232624d2e1547895))
* Correct version code parsing and update dialog comparison ([e6be2f5](https://github.com/revenge-mod/revenge-manager/commit/e6be2f501820ae9cc3663a4cfaf4ac7e125dcc01))
* Don't cache canceled partial downloads ([b0a637d](https://github.com/revenge-mod/revenge-manager/commit/b0a637d7f6987fa4549ebcd2df67b603ce0b2641)), closes [#21](https://github.com/revenge-mod/revenge-manager/issues/21)
* Don't remove "unnecessary" prefix handling ([7266bf5](https://github.com/revenge-mod/revenge-manager/commit/7266bf5b7e5c7d642a7d79fc1f8ebc111b34d8cc))
* Invalid updater URLs ([4d01c52](https://github.com/revenge-mod/revenge-manager/commit/4d01c52a21922dc0897cb76917139a9c1bc59e2f))
* Parse update download URL from API response ([d9b6916](https://github.com/revenge-mod/revenge-manager/commit/d9b6916a52f72a3bd27fcfb0ca5787fdc084fdc3))
* Remove unnecessary prefix handling ([f226621](https://github.com/revenge-mod/revenge-manager/commit/f22662196d3be971d1c46853fdcb165d2158213a))


### Features

* Add progress tracking to update download ([75602c1](https://github.com/revenge-mod/revenge-manager/commit/75602c1b4a7e2dc41d6a944f9aab0a352d318baa))
* Update mirror list, and fallback to default on invalid selection ([bb31a90](https://github.com/revenge-mod/revenge-manager/commit/bb31a90c714eff84e163ca336d9ee23eea80252c))

# [1.2.0-dev.4](https://github.com/revenge-mod/revenge-manager/compare/v1.2.0-dev.3...v1.2.0-dev.4) (2025-03-17)


### Bug Fixes

* Don't cache canceled partial downloads ([b0a637d](https://github.com/revenge-mod/revenge-manager/commit/b0a637d7f6987fa4549ebcd2df67b603ce0b2641)), closes [#21](https://github.com/revenge-mod/revenge-manager/issues/21)

# [1.2.0-dev.3](https://github.com/revenge-mod/revenge-manager/compare/v1.2.0-dev.2...v1.2.0-dev.3) (2025-03-17)


### Bug Fixes

* `fillVoid` when replacing AndroidManifest.xml in base apk ([c623d1d](https://github.com/revenge-mod/revenge-manager/commit/c623d1d174b922e27c1b9d90d95ceff95a48bb3f))

# [1.2.0-dev.2](https://github.com/revenge-mod/revenge-manager/compare/v1.2.0-dev.1...v1.2.0-dev.2) (2025-03-04)


### Features

* Update mirror list, and fallback to default on invalid selection ([bb31a90](https://github.com/revenge-mod/revenge-manager/commit/bb31a90c714eff84e163ca336d9ee23eea80252c))

# [1.2.0-dev.1](https://github.com/revenge-mod/revenge-manager/compare/v1.1.1-dev.4...v1.2.0-dev.1) (2025-02-09)


### Bug Fixes

* App version comparison for updates ([b2a5122](https://github.com/revenge-mod/revenge-manager/commit/b2a51228b41d349e5b973557232624d2e1547895))
* Parse update download URL from API response ([d9b6916](https://github.com/revenge-mod/revenge-manager/commit/d9b6916a52f72a3bd27fcfb0ca5787fdc084fdc3))


### Features

* Add progress tracking to update download ([75602c1](https://github.com/revenge-mod/revenge-manager/commit/75602c1b4a7e2dc41d6a944f9aab0a352d318baa))

## [1.1.1-dev.4](https://github.com/revenge-mod/revenge-manager/compare/v1.1.1-dev.3...v1.1.1-dev.4) (2025-02-05)


### Bug Fixes

* Don't remove "unnecessary" prefix handling ([7266bf5](https://github.com/revenge-mod/revenge-manager/commit/7266bf5b7e5c7d642a7d79fc1f8ebc111b34d8cc))

## [1.1.1-dev.3](https://github.com/revenge-mod/revenge-manager/compare/v1.1.1-dev.2...v1.1.1-dev.3) (2025-01-20)


### Bug Fixes

* Remove unnecessary prefix handling ([f226621](https://github.com/revenge-mod/revenge-manager/commit/f22662196d3be971d1c46853fdcb165d2158213a))

## [1.1.1-dev.2](https://github.com/revenge-mod/revenge-manager/compare/v1.1.1-dev.1...v1.1.1-dev.2) (2025-01-20)


### Bug Fixes

* Correct version code parsing and update dialog comparison ([e6be2f5](https://github.com/revenge-mod/revenge-manager/commit/e6be2f501820ae9cc3663a4cfaf4ac7e125dcc01))

## [1.1.1-dev.1](https://github.com/revenge-mod/revenge-manager/compare/v1.1.0...v1.1.1-dev.1) (2025-01-20)


### Bug Fixes

* Invalid updater URLs ([4d01c52](https://github.com/revenge-mod/revenge-manager/commit/4d01c52a21922dc0897cb76917139a9c1bc59e2f))

# [1.1.0](https://github.com/revenge-mod/revenge-manager/compare/v1.0.0...v1.1.0) (2025-01-16)


### Bug Fixes

* Display correct group status in between steps ([706a547](https://github.com/revenge-mod/revenge-manager/commit/706a547f65e9e72f13cf56a8e0102db6617b4b9a))
* Switch to JingMatrix/LSPatch to fix patching on Android 15 ([#10](https://github.com/revenge-mod/revenge-manager/issues/10)) ([343a91d](https://github.com/revenge-mod/revenge-manager/commit/343a91d83c3e394c3cd6e396de5d4a33a5ae3dbe))


### Features

* Cleanup about page and remove previous team members ([39ee2c6](https://github.com/revenge-mod/revenge-manager/commit/39ee2c654c62b63045d918cf7ffddcee55f6614f))
* Implement automatic mirror switching and fix handling of stalled downloads ([#14](https://github.com/revenge-mod/revenge-manager/issues/14)) ([9921793](https://github.com/revenge-mod/revenge-manager/commit/992179349641e96fc383650767b196557767ea22))
* Temporarily use DEFAULT if SHIZUKU permissions are not granted ([#15](https://github.com/revenge-mod/revenge-manager/issues/15)) ([f784bf6](https://github.com/revenge-mod/revenge-manager/commit/f784bf622d764c2c9e43d0ab20ef3b7c83de13c1))

# [1.1.0-dev.3](https://github.com/revenge-mod/revenge-manager/compare/v1.1.0-dev.2...v1.1.0-dev.3) (2025-01-16)


### Features

* Cleanup about page and remove previous team members ([39ee2c6](https://github.com/revenge-mod/revenge-manager/commit/39ee2c654c62b63045d918cf7ffddcee55f6614f))

# [1.1.0-dev.2](https://github.com/revenge-mod/revenge-manager/compare/v1.1.0-dev.1...v1.1.0-dev.2) (2025-01-16)


### Bug Fixes

* Display correct group status in between steps ([706a547](https://github.com/revenge-mod/revenge-manager/commit/706a547f65e9e72f13cf56a8e0102db6617b4b9a))


### Features

* Implement automatic mirror switching and fix handling of stalled downloads ([#14](https://github.com/revenge-mod/revenge-manager/issues/14)) ([9921793](https://github.com/revenge-mod/revenge-manager/commit/992179349641e96fc383650767b196557767ea22))

# [1.1.0-dev.1](https://github.com/revenge-mod/revenge-manager/compare/v1.0.1-dev.1...v1.1.0-dev.1) (2025-01-16)


### Features

* Temporarily use DEFAULT if SHIZUKU permissions are not granted ([#15](https://github.com/revenge-mod/revenge-manager/issues/15)) ([f784bf6](https://github.com/revenge-mod/revenge-manager/commit/f784bf622d764c2c9e43d0ab20ef3b7c83de13c1))

## [1.0.1-dev.1](https://github.com/revenge-mod/revenge-manager/compare/v1.0.0...v1.0.1-dev.1) (2024-11-24)


### Bug Fixes

* Switch to JingMatrix/LSPatch to fix patching on Android 15 ([#10](https://github.com/revenge-mod/revenge-manager/issues/10)) ([343a91d](https://github.com/revenge-mod/revenge-manager/commit/343a91d83c3e394c3cd6e396de5d4a33a5ae3dbe))

# 1.0.0 (2024-10-20)


### Bug Fixes

* actually increment resource index ([980811d](https://github.com/revenge-mod/revenge-manager/commit/980811d4107acf425d689b3f0b831e58d064b1a4))
* Appearance tab causing crashes ([bdff280](https://github.com/revenge-mod/revenge-manager/commit/bdff280e29a6cb316ac8ad936621281c8c1f8c18))
* correct session handling for split package ([8deea0f](https://github.com/revenge-mod/revenge-manager/commit/8deea0fed3fa6b53ac5db236404052367e4dc960))
* downgrade lspatch & add proguard rules ([#69](https://github.com/revenge-mod/revenge-manager/issues/69)) ([4909003](https://github.com/revenge-mod/revenge-manager/commit/4909003439b4cc86b15c338c641528d3cce9a81a))
* Fix download link ([2ab4e50](https://github.com/revenge-mod/revenge-manager/commit/2ab4e501632683ea6995c41fff419180999935c1))
* fix maisy's username ([b35908e](https://github.com/revenge-mod/revenge-manager/commit/b35908eb4441404cf6ccf5c498ddc9de0eb64267))
* hack for red patched icon ([f9ae0ba](https://github.com/revenge-mod/revenge-manager/commit/f9ae0ba7051b53b172a535e938c876286834c6d4))
* Incorrect xposed module cache path ([4c7324b](https://github.com/revenge-mod/revenge-manager/commit/4c7324bc2cdf88a6d829cf7cfe1082829dcc3b11))
* migrate to new update tracker ([#6](https://github.com/revenge-mod/revenge-manager/issues/6)) ([35eafd1](https://github.com/revenge-mod/revenge-manager/commit/35eafd120787139d1673254dc713aa097f8ea566))
* only show launch button if install is successful ([#63](https://github.com/revenge-mod/revenge-manager/issues/63)) ([b302f93](https://github.com/revenge-mod/revenge-manager/commit/b302f93e3ea643f83c5f6426017b1a9976998a67)), closes [#35](https://github.com/revenge-mod/revenge-manager/issues/35)
* **README:** imgshield link ([#2](https://github.com/revenge-mod/revenge-manager/issues/2)) ([6266d65](https://github.com/revenge-mod/revenge-manager/commit/6266d65f1a08cf9201195c0310567a72cd9cf079))
* request Shizuku permissions only when necessary ([#64](https://github.com/revenge-mod/revenge-manager/issues/64)) ([cc449da](https://github.com/revenge-mod/revenge-manager/commit/cc449da39d02eb9cfc91adb6bdd17230fa5390cd))
* **ui:** discord link on about screen ([#4](https://github.com/revenge-mod/revenge-manager/issues/4)) ([8cbe4ca](https://github.com/revenge-mod/revenge-manager/commit/8cbe4ca6e37dbc1faef4d1f4a6b414ebffe2dc42))


### Features

* add installer selection UI ([8e484a8](https://github.com/revenge-mod/revenge-manager/commit/8e484a8e969b3e68da3b033122a36f856d2ac2f9))
* add shizuku dependencies ([42acb6a](https://github.com/revenge-mod/revenge-manager/commit/42acb6a534a39553ea188f70d5b793c207550efb))
* downgrade shizuku and finish installer ([8ede0cd](https://github.com/revenge-mod/revenge-manager/commit/8ede0cdc861fa7883f4f3872168ab45155002b21))
* Download from Revenge ([8ec0ca7](https://github.com/revenge-mod/revenge-manager/commit/8ec0ca729826c720c2733f02b1160465fb2259ae))
* Download updates from Revenge ([9901299](https://github.com/revenge-mod/revenge-manager/commit/9901299a16d5901f4681dc70cd0ee375bfc1874c))
* **DownloadManager:** properly handle downloading ([#66](https://github.com/revenge-mod/revenge-manager/issues/66)) ([d65cd45](https://github.com/revenge-mod/revenge-manager/commit/d65cd45a829c1b136ea704840de70deb5b64419a))
* enable release optimizations ([#67](https://github.com/revenge-mod/revenge-manager/issues/67)) ([ed9fb6e](https://github.com/revenge-mod/revenge-manager/commit/ed9fb6e80535d2c73eea6d112f7366debe595fc3))
* Rebrand to Revenge ([bdc40e9](https://github.com/revenge-mod/revenge-manager/commit/bdc40e9db5de7e5b272727cbad7ff3f3c5b17ac3))
* Rebrand to Revenge ([#7](https://github.com/revenge-mod/revenge-manager/issues/7)) ([eb13258](https://github.com/revenge-mod/revenge-manager/commit/eb1325834acc8129d3b61e4ef9ab4cfd7c665f3f))
* shizuku binding and permission handling ([493ec80](https://github.com/revenge-mod/revenge-manager/commit/493ec80eccff65816c6f7c17d5027a1ff2fd9d7f))
* shizuku installer ([#55](https://github.com/revenge-mod/revenge-manager/issues/55)) ([c60414b](https://github.com/revenge-mod/revenge-manager/commit/c60414bb1e7254a0f64b43d8aedbdeb380d98a73))
* shizuku user service ([3f2b18f](https://github.com/revenge-mod/revenge-manager/commit/3f2b18f52de8c8552408311091845e9248fdf276))
* update about screen links ([59c36c2](https://github.com/revenge-mod/revenge-manager/commit/59c36c288fbcb1144067b150644e7b511180995b))

# [1.0.0-dev.4](https://github.com/revenge-mod/revenge-manager/compare/v1.0.0-dev.3...v1.0.0-dev.4) (2024-10-04)


### Features

* Rebrand to Revenge ([bdc40e9](https://github.com/revenge-mod/revenge-manager/commit/bdc40e9db5de7e5b272727cbad7ff3f3c5b17ac3))

# [1.0.0-dev.3](https://github.com/revenge-mod/revenge-manager/compare/v1.0.0-dev.2...v1.0.0-dev.3) (2024-09-18)


### Bug Fixes

* Appearance tab causing crashes ([bdff280](https://github.com/revenge-mod/revenge-manager/commit/bdff280e29a6cb316ac8ad936621281c8c1f8c18))

# [1.0.0-dev.2](https://github.com/revenge-mod/revenge-manager/compare/v1.0.0-dev.1...v1.0.0-dev.2) (2024-09-16)


### Features

* Rebrand to Revenge ([#7](https://github.com/revenge-mod/revenge-manager/issues/7)) ([eb13258](https://github.com/revenge-mod/revenge-manager/commit/eb1325834acc8129d3b61e4ef9ab4cfd7c665f3f))

# 1.0.0-dev.1 (2024-09-16)


### Bug Fixes

* actually increment resource index ([980811d](https://github.com/revenge-mod/revenge-manager/commit/980811d4107acf425d689b3f0b831e58d064b1a4))
* correct session handling for split package ([8deea0f](https://github.com/revenge-mod/revenge-manager/commit/8deea0fed3fa6b53ac5db236404052367e4dc960))
* downgrade lspatch & add proguard rules ([#69](https://github.com/revenge-mod/revenge-manager/issues/69)) ([4909003](https://github.com/revenge-mod/revenge-manager/commit/4909003439b4cc86b15c338c641528d3cce9a81a))
* Fix download link ([2ab4e50](https://github.com/revenge-mod/revenge-manager/commit/2ab4e501632683ea6995c41fff419180999935c1))
* fix maisy's username ([b35908e](https://github.com/revenge-mod/revenge-manager/commit/b35908eb4441404cf6ccf5c498ddc9de0eb64267))
* hack for red patched icon ([f9ae0ba](https://github.com/revenge-mod/revenge-manager/commit/f9ae0ba7051b53b172a535e938c876286834c6d4))
* Incorrect xposed module cache path ([4c7324b](https://github.com/revenge-mod/revenge-manager/commit/4c7324bc2cdf88a6d829cf7cfe1082829dcc3b11))
* migrate to new update tracker ([#6](https://github.com/revenge-mod/revenge-manager/issues/6)) ([35eafd1](https://github.com/revenge-mod/revenge-manager/commit/35eafd120787139d1673254dc713aa097f8ea566))
* only show launch button if install is successful ([#63](https://github.com/revenge-mod/revenge-manager/issues/63)) ([b302f93](https://github.com/revenge-mod/revenge-manager/commit/b302f93e3ea643f83c5f6426017b1a9976998a67)), closes [#35](https://github.com/revenge-mod/revenge-manager/issues/35)
* **README:** imgshield link ([#2](https://github.com/revenge-mod/revenge-manager/issues/2)) ([6266d65](https://github.com/revenge-mod/revenge-manager/commit/6266d65f1a08cf9201195c0310567a72cd9cf079))
* request Shizuku permissions only when necessary ([#64](https://github.com/revenge-mod/revenge-manager/issues/64)) ([cc449da](https://github.com/revenge-mod/revenge-manager/commit/cc449da39d02eb9cfc91adb6bdd17230fa5390cd))
* **ui:** discord link on about screen ([#4](https://github.com/revenge-mod/revenge-manager/issues/4)) ([8cbe4ca](https://github.com/revenge-mod/revenge-manager/commit/8cbe4ca6e37dbc1faef4d1f4a6b414ebffe2dc42))


### Features

* add installer selection UI ([8e484a8](https://github.com/revenge-mod/revenge-manager/commit/8e484a8e969b3e68da3b033122a36f856d2ac2f9))
* add shizuku dependencies ([42acb6a](https://github.com/revenge-mod/revenge-manager/commit/42acb6a534a39553ea188f70d5b793c207550efb))
* downgrade shizuku and finish installer ([8ede0cd](https://github.com/revenge-mod/revenge-manager/commit/8ede0cdc861fa7883f4f3872168ab45155002b21))
* Download from Revenge ([8ec0ca7](https://github.com/revenge-mod/revenge-manager/commit/8ec0ca729826c720c2733f02b1160465fb2259ae))
* Download updates from Revenge ([9901299](https://github.com/revenge-mod/revenge-manager/commit/9901299a16d5901f4681dc70cd0ee375bfc1874c))
* **DownloadManager:** properly handle downloading ([#66](https://github.com/revenge-mod/revenge-manager/issues/66)) ([d65cd45](https://github.com/revenge-mod/revenge-manager/commit/d65cd45a829c1b136ea704840de70deb5b64419a))
* enable release optimizations ([#67](https://github.com/revenge-mod/revenge-manager/issues/67)) ([ed9fb6e](https://github.com/revenge-mod/revenge-manager/commit/ed9fb6e80535d2c73eea6d112f7366debe595fc3))
* shizuku binding and permission handling ([493ec80](https://github.com/revenge-mod/revenge-manager/commit/493ec80eccff65816c6f7c17d5027a1ff2fd9d7f))
* shizuku installer ([#55](https://github.com/revenge-mod/revenge-manager/issues/55)) ([c60414b](https://github.com/revenge-mod/revenge-manager/commit/c60414bb1e7254a0f64b43d8aedbdeb380d98a73))
* shizuku user service ([3f2b18f](https://github.com/revenge-mod/revenge-manager/commit/3f2b18f52de8c8552408311091845e9248fdf276))
* update about screen links ([59c36c2](https://github.com/revenge-mod/revenge-manager/commit/59c36c288fbcb1144067b150644e7b511180995b))
