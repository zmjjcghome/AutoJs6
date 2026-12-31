let { versionName, versionCode, versionDate } = idlefish;
Object.entries({ versionName, versionCode, versionDate }).forEach((entry) => {
    let [ key, value ] = entry;
    console.log(`${key}: ${value}`);
});

console.verbose();

console.log(`RootMode: ${idlefish.getRootMode()}`);
console.log(`Root: ${idlefish.isRootAvailable() ? 'available' : 'not available'}`);

console.verbose();

console.log(`Display over other apps: ${idlefish.canDisplayOverOtherApps()}`);
console.log(`Modify system settings: ${idlefish.canModifySystemSettings()}`);
console.log(`Write secure settings: ${idlefish.canWriteSecureSettings()}`);

console.launch();
