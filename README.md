# fdx-box3d

Debug rendering, instanced drawing, and math conversions for jBox3D applications using libFDX. The adapter depends on [libFDX](https://github.com/libfdx/libfdx) and [jBox3D](https://github.com/xpenatan/jBox3D). The [version catalog](gradle/libs.versions.toml) records the compatible versions. Select the matching jBox3D runtime for each application platform.

## Use a snapshot

A successful [Snapshot workflow](https://github.com/libfdx/fdx-box3d/actions/workflows/snapshot.yml) publishes `io.github.libfdx:box3d_ext:<commit>-SNAPSHOT` on Sonatype. Replace `<commit>` with the first seven characters of the fdx-box3d commit from that run.

```kotlin
repositories {
    mavenCentral()
    maven("https://central.sonatype.com/repository/maven-snapshots/")
}

dependencies {
    implementation("com.github.xpenatan.jBox3D:core:<binding-version>")
    implementation("io.github.libfdx:box3d_ext:<commit>-SNAPSHOT")
}
```

## Box3D debug rendering

`FdxDebugRenderer` caches geometry by Box3D geometry ID and exact scale. On
graphics providers with instanced drawing, repeated solids, shadow casters, and
depth-tested wireframes are submitted as one draw per shared geometry instead
of one `ModelBatch` draw per body. `getVisibleInstanceCount()`,
`getSolidDrawCallCount()`, `getShadowDrawCallCount()`, and
`getWireDrawCallCount()` expose the latest-frame counts for profiling. A
provider without instanced drawing uses the regular model and immediate-line
paths; this is a graphics-capability path, not a Box3D API compatibility layer.
