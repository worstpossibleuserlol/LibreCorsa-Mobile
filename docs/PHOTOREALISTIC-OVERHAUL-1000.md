LIBRECORSA MOBILE — PHOTOREALISTIC RACING GAME MASTER CHECKLIST
1,000 feature requirements. Copy/paste-ready. Treat each line as a separate requirement.

IMPORTANT IMPLEMENTATION RULES
- Build on the existing LibreCorsa Mobile repository and actual simulator engine; do not create a disconnected replacement.
- Inspect the engine and its real APIs before implementing. Do not invent settings, shaders, asset paths or physics features.
- Use original or properly licensed cars, circuits, textures, audio and branding. Record attribution and licenses.
- Prioritize realism, visual quality and simulation fidelity. Do not fake a feature with a decorative menu toggle.
- Keep physics stable and measurable. Graphics quality must not silently change vehicle physics.
- Test changes in the actual simulator and on Android. Report what passed and what remains untested.
- Do not claim photorealism until the rendered result is visually and technically verified.

THE 1,000-ITEM CHECKLIST

## Rendering and image quality
0001. World geometry: high-density detail.
0002. World geometry: physically based shading.
0003. World geometry: fine surface normals.
0004. World geometry: realistic roughness response.
0005. World geometry: distance-aware level of detail.
0006. Vehicle geometry: high-density detail.
0007. Vehicle geometry: physically based shading.
0008. Vehicle geometry: fine surface normals.
0009. Vehicle geometry: realistic roughness response.
0010. Vehicle geometry: distance-aware level of detail.
0011. Track geometry: high-density detail.
0012. Track geometry: physically based shading.
0013. Track geometry: fine surface normals.
0014. Track geometry: realistic roughness response.
0015. Track geometry: distance-aware level of detail.
0016. Vegetation: high-density detail.
0017. Vegetation: physically based shading.
0018. Vegetation: fine surface normals.
0019. Vegetation: realistic roughness response.
0020. Vegetation: distance-aware level of detail.
0021. Distant scenery: high-density detail.
0022. Distant scenery: physically based shading.
0023. Distant scenery: fine surface normals.
0024. Distant scenery: realistic roughness response.
0025. Distant scenery: distance-aware level of detail.
0026. Cockpit view: high-density detail.
0027. Cockpit view: physically based shading.
0028. Cockpit view: fine surface normals.
0029. Cockpit view: realistic roughness response.
0030. Cockpit view: distance-aware level of detail.
0031. Transparent surfaces: high-density detail.
0032. Transparent surfaces: physically based shading.
0033. Transparent surfaces: fine surface normals.
0034. Transparent surfaces: realistic roughness response.
0035. Transparent surfaces: distance-aware level of detail.
0036. Particle effects: high-density detail.
0037. Particle effects: physically based shading.
0038. Particle effects: fine surface normals.
0039. Particle effects: realistic roughness response.
0040. Particle effects: distance-aware level of detail.

## Lighting
0041. Sunlight: physically based intensity.
0042. Sunlight: accurate color temperature.
0043. Sunlight: soft light falloff.
0044. Sunlight: dynamic day-night response.
0045. Sunlight: correct material interaction.
0046. Skylight: physically based intensity.
0047. Skylight: accurate color temperature.
0048. Skylight: soft light falloff.
0049. Skylight: dynamic day-night response.
0050. Skylight: correct material interaction.
0051. Headlights: physically based intensity.
0052. Headlights: accurate color temperature.
0053. Headlights: soft light falloff.
0054. Headlights: dynamic day-night response.
0055. Headlights: correct material interaction.
0056. Brake lights: physically based intensity.
0057. Brake lights: accurate color temperature.
0058. Brake lights: soft light falloff.
0059. Brake lights: dynamic day-night response.
0060. Brake lights: correct material interaction.
0061. Taillights: physically based intensity.
0062. Taillights: accurate color temperature.
0063. Taillights: soft light falloff.
0064. Taillights: dynamic day-night response.
0065. Taillights: correct material interaction.
0066. Pit lighting: physically based intensity.
0067. Pit lighting: accurate color temperature.
0068. Pit lighting: soft light falloff.
0069. Pit lighting: dynamic day-night response.
0070. Pit lighting: correct material interaction.
0071. Street lighting: physically based intensity.
0072. Street lighting: accurate color temperature.
0073. Street lighting: soft light falloff.
0074. Street lighting: dynamic day-night response.
0075. Street lighting: correct material interaction.
0076. Dashboard lighting: physically based intensity.
0077. Dashboard lighting: accurate color temperature.
0078. Dashboard lighting: soft light falloff.
0079. Dashboard lighting: dynamic day-night response.
0080. Dashboard lighting: correct material interaction.

## Shadows
0081. Vehicle shadows: soft contact detail.
0082. Vehicle shadows: stable temporal filtering.
0083. Vehicle shadows: correct direction.
0084. Vehicle shadows: distance-aware resolution.
0085. Vehicle shadows: minimal flicker.
0086. Wheel shadows: soft contact detail.
0087. Wheel shadows: stable temporal filtering.
0088. Wheel shadows: correct direction.
0089. Wheel shadows: distance-aware resolution.
0090. Wheel shadows: minimal flicker.
0091. Tree shadows: soft contact detail.
0092. Tree shadows: stable temporal filtering.
0093. Tree shadows: correct direction.
0094. Tree shadows: distance-aware resolution.
0095. Tree shadows: minimal flicker.
0096. Barrier shadows: soft contact detail.
0097. Barrier shadows: stable temporal filtering.
0098. Barrier shadows: correct direction.
0099. Barrier shadows: distance-aware resolution.
0100. Barrier shadows: minimal flicker.
0101. Grandstand shadows: soft contact detail.
0102. Grandstand shadows: stable temporal filtering.
0103. Grandstand shadows: correct direction.
0104. Grandstand shadows: distance-aware resolution.
0105. Grandstand shadows: minimal flicker.
0106. Cockpit shadows: soft contact detail.
0107. Cockpit shadows: stable temporal filtering.
0108. Cockpit shadows: correct direction.
0109. Cockpit shadows: distance-aware resolution.
0110. Cockpit shadows: minimal flicker.
0111. Pit equipment shadows: soft contact detail.
0112. Pit equipment shadows: stable temporal filtering.
0113. Pit equipment shadows: correct direction.
0114. Pit equipment shadows: distance-aware resolution.
0115. Pit equipment shadows: minimal flicker.
0116. Trackside object shadows: soft contact detail.
0117. Trackside object shadows: stable temporal filtering.
0118. Trackside object shadows: correct direction.
0119. Trackside object shadows: distance-aware resolution.
0120. Trackside object shadows: minimal flicker.

## Materials and textures
0121. Asphalt: 4K or higher source textures.
0122. Asphalt: PBR albedo maps.
0123. Asphalt: normal maps.
0124. Asphalt: roughness maps.
0125. Asphalt: ambient occlusion maps.
0126. Concrete: 4K or higher source textures.
0127. Concrete: PBR albedo maps.
0128. Concrete: normal maps.
0129. Concrete: roughness maps.
0130. Concrete: ambient occlusion maps.
0131. Rubber: 4K or higher source textures.
0132. Rubber: PBR albedo maps.
0133. Rubber: normal maps.
0134. Rubber: roughness maps.
0135. Rubber: ambient occlusion maps.
0136. Paint: 4K or higher source textures.
0137. Paint: PBR albedo maps.
0138. Paint: normal maps.
0139. Paint: roughness maps.
0140. Paint: ambient occlusion maps.
0141. Carbon fiber: 4K or higher source textures.
0142. Carbon fiber: PBR albedo maps.
0143. Carbon fiber: normal maps.
0144. Carbon fiber: roughness maps.
0145. Carbon fiber: ambient occlusion maps.
0146. Brushed metal: 4K or higher source textures.
0147. Brushed metal: PBR albedo maps.
0148. Brushed metal: normal maps.
0149. Brushed metal: roughness maps.
0150. Brushed metal: ambient occlusion maps.
0151. Glass: 4K or higher source textures.
0152. Glass: PBR albedo maps.
0153. Glass: normal maps.
0154. Glass: roughness maps.
0155. Glass: ambient occlusion maps.
0156. Leather: 4K or higher source textures.
0157. Leather: PBR albedo maps.
0158. Leather: normal maps.
0159. Leather: roughness maps.
0160. Leather: ambient occlusion maps.

## Weather and atmosphere
0161. Clear sky: smooth transitions.
0162. Clear sky: accurate visibility changes.
0163. Clear sky: lighting response.
0164. Clear sky: surface interaction.
0165. Clear sky: time-of-day variation.
0166. Cloud layers: smooth transitions.
0167. Cloud layers: accurate visibility changes.
0168. Cloud layers: lighting response.
0169. Cloud layers: surface interaction.
0170. Cloud layers: time-of-day variation.
0171. Light rain: smooth transitions.
0172. Light rain: accurate visibility changes.
0173. Light rain: lighting response.
0174. Light rain: surface interaction.
0175. Light rain: time-of-day variation.
0176. Heavy rain: smooth transitions.
0177. Heavy rain: accurate visibility changes.
0178. Heavy rain: lighting response.
0179. Heavy rain: surface interaction.
0180. Heavy rain: time-of-day variation.
0181. Mist: smooth transitions.
0182. Mist: accurate visibility changes.
0183. Mist: lighting response.
0184. Mist: surface interaction.
0185. Mist: time-of-day variation.
0186. Fog: smooth transitions.
0187. Fog: accurate visibility changes.
0188. Fog: lighting response.
0189. Fog: surface interaction.
0190. Fog: time-of-day variation.
0191. Wind: smooth transitions.
0192. Wind: accurate visibility changes.
0193. Wind: lighting response.
0194. Wind: surface interaction.
0195. Wind: time-of-day variation.
0196. Storm conditions: smooth transitions.
0197. Storm conditions: accurate visibility changes.
0198. Storm conditions: lighting response.
0199. Storm conditions: surface interaction.
0200. Storm conditions: time-of-day variation.

## Track surfaces and details
0201. Racing asphalt: accurate geometry.
0202. Racing asphalt: surface texture variation.
0203. Racing asphalt: wear and aging.
0204. Racing asphalt: collision response.
0205. Racing asphalt: wet and dry variants.
0206. Pit lane: accurate geometry.
0207. Pit lane: surface texture variation.
0208. Pit lane: wear and aging.
0209. Pit lane: collision response.
0210. Pit lane: wet and dry variants.
0211. Kerbs: accurate geometry.
0212. Kerbs: surface texture variation.
0213. Kerbs: wear and aging.
0214. Kerbs: collision response.
0215. Kerbs: wet and dry variants.
0216. Runoff areas: accurate geometry.
0217. Runoff areas: surface texture variation.
0218. Runoff areas: wear and aging.
0219. Runoff areas: collision response.
0220. Runoff areas: wet and dry variants.
0221. Grid boxes: accurate geometry.
0222. Grid boxes: surface texture variation.
0223. Grid boxes: wear and aging.
0224. Grid boxes: collision response.
0225. Grid boxes: wet and dry variants.
0226. Start-finish line: accurate geometry.
0227. Start-finish line: surface texture variation.
0228. Start-finish line: wear and aging.
0229. Start-finish line: collision response.
0230. Start-finish line: wet and dry variants.
0231. Drain covers: accurate geometry.
0232. Drain covers: surface texture variation.
0233. Drain covers: wear and aging.
0234. Drain covers: collision response.
0235. Drain covers: wet and dry variants.
0236. Painted markings: accurate geometry.
0237. Painted markings: surface texture variation.
0238. Painted markings: wear and aging.
0239. Painted markings: collision response.
0240. Painted markings: wet and dry variants.

## Circuit environments
0241. Grandstands: high-detail models.
0242. Grandstands: correct scale.
0243. Grandstands: material variation.
0244. Grandstands: crowd or activity detail.
0245. Grandstands: distance-based rendering.
0246. Pit buildings: high-detail models.
0247. Pit buildings: correct scale.
0248. Pit buildings: material variation.
0249. Pit buildings: crowd or activity detail.
0250. Pit buildings: distance-based rendering.
0251. Paddock: high-detail models.
0252. Paddock: correct scale.
0253. Paddock: material variation.
0254. Paddock: crowd or activity detail.
0255. Paddock: distance-based rendering.
0256. Marshal posts: high-detail models.
0257. Marshal posts: correct scale.
0258. Marshal posts: material variation.
0259. Marshal posts: crowd or activity detail.
0260. Marshal posts: distance-based rendering.
0261. Catch fencing: high-detail models.
0262. Catch fencing: correct scale.
0263. Catch fencing: material variation.
0264. Catch fencing: crowd or activity detail.
0265. Catch fencing: distance-based rendering.
0266. Advertising boards: high-detail models.
0267. Advertising boards: correct scale.
0268. Advertising boards: material variation.
0269. Advertising boards: crowd or activity detail.
0270. Advertising boards: distance-based rendering.
0271. Service roads: high-detail models.
0272. Service roads: correct scale.
0273. Service roads: material variation.
0274. Service roads: crowd or activity detail.
0275. Service roads: distance-based rendering.
0276. Trackside trees: high-detail models.
0277. Trackside trees: correct scale.
0278. Trackside trees: material variation.
0279. Trackside trees: crowd or activity detail.
0280. Trackside trees: distance-based rendering.

## Roads and open-world scenery
0281. Mountain roads: terrain blending.
0282. Mountain roads: realistic roadside props.
0283. Mountain roads: accurate road markings.
0284. Mountain roads: natural vegetation.
0285. Mountain roads: long-distance vistas.
0286. Coastal roads: terrain blending.
0287. Coastal roads: realistic roadside props.
0288. Coastal roads: accurate road markings.
0289. Coastal roads: natural vegetation.
0290. Coastal roads: long-distance vistas.
0291. Forest roads: terrain blending.
0292. Forest roads: realistic roadside props.
0293. Forest roads: accurate road markings.
0294. Forest roads: natural vegetation.
0295. Forest roads: long-distance vistas.
0296. City streets: terrain blending.
0297. City streets: realistic roadside props.
0298. City streets: accurate road markings.
0299. City streets: natural vegetation.
0300. City streets: long-distance vistas.
0301. Tunnels: terrain blending.
0302. Tunnels: realistic roadside props.
0303. Tunnels: accurate road markings.
0304. Tunnels: natural vegetation.
0305. Tunnels: long-distance vistas.
0306. Bridges: terrain blending.
0307. Bridges: realistic roadside props.
0308. Bridges: accurate road markings.
0309. Bridges: natural vegetation.
0310. Bridges: long-distance vistas.
0311. Rural roads: terrain blending.
0312. Rural roads: realistic roadside props.
0313. Rural roads: accurate road markings.
0314. Rural roads: natural vegetation.
0315. Rural roads: long-distance vistas.
0316. Industrial zones: terrain blending.
0317. Industrial zones: realistic roadside props.
0318. Industrial zones: accurate road markings.
0319. Industrial zones: natural vegetation.
0320. Industrial zones: long-distance vistas.

## Car exterior design
0321. Body panels: accurate panel gaps.
0322. Body panels: paint clearcoat response.
0323. Body panels: fine reflections.
0324. Body panels: correct deformation zones.
0325. Body panels: high-resolution surface detail.
0326. Front bumper: accurate panel gaps.
0327. Front bumper: paint clearcoat response.
0328. Front bumper: fine reflections.
0329. Front bumper: correct deformation zones.
0330. Front bumper: high-resolution surface detail.
0331. Rear bumper: accurate panel gaps.
0332. Rear bumper: paint clearcoat response.
0333. Rear bumper: fine reflections.
0334. Rear bumper: correct deformation zones.
0335. Rear bumper: high-resolution surface detail.
0336. Bonnet: accurate panel gaps.
0337. Bonnet: paint clearcoat response.
0338. Bonnet: fine reflections.
0339. Bonnet: correct deformation zones.
0340. Bonnet: high-resolution surface detail.
0341. Roof: accurate panel gaps.
0342. Roof: paint clearcoat response.
0343. Roof: fine reflections.
0344. Roof: correct deformation zones.
0345. Roof: high-resolution surface detail.
0346. Doors: accurate panel gaps.
0347. Doors: paint clearcoat response.
0348. Doors: fine reflections.
0349. Doors: correct deformation zones.
0350. Doors: high-resolution surface detail.
0351. Side skirts: accurate panel gaps.
0352. Side skirts: paint clearcoat response.
0353. Side skirts: fine reflections.
0354. Side skirts: correct deformation zones.
0355. Side skirts: high-resolution surface detail.
0356. Rear wing: accurate panel gaps.
0357. Rear wing: paint clearcoat response.
0358. Rear wing: fine reflections.
0359. Rear wing: correct deformation zones.
0360. Rear wing: high-resolution surface detail.

## Car cockpit and interior
0361. Dashboard: readable labels.
0362. Dashboard: stitched materials.
0363. Dashboard: screen animations.
0364. Dashboard: wear details.
0365. Dashboard: correct driver perspective.
0366. Steering wheel: readable labels.
0367. Steering wheel: stitched materials.
0368. Steering wheel: screen animations.
0369. Steering wheel: wear details.
0370. Steering wheel: correct driver perspective.
0371. Seats: readable labels.
0372. Seats: stitched materials.
0373. Seats: screen animations.
0374. Seats: wear details.
0375. Seats: correct driver perspective.
0376. Seat belts: readable labels.
0377. Seat belts: stitched materials.
0378. Seat belts: screen animations.
0379. Seat belts: wear details.
0380. Seat belts: correct driver perspective.
0381. Pedals: readable labels.
0382. Pedals: stitched materials.
0383. Pedals: screen animations.
0384. Pedals: wear details.
0385. Pedals: correct driver perspective.
0386. Gear selector: readable labels.
0387. Gear selector: stitched materials.
0388. Gear selector: screen animations.
0389. Gear selector: wear details.
0390. Gear selector: correct driver perspective.
0391. Instrument cluster: readable labels.
0392. Instrument cluster: stitched materials.
0393. Instrument cluster: screen animations.
0394. Instrument cluster: wear details.
0395. Instrument cluster: correct driver perspective.
0396. Door trim: readable labels.
0397. Door trim: stitched materials.
0398. Door trim: screen animations.
0399. Door trim: wear details.
0400. Door trim: correct driver perspective.

## Wheels and tyres
0401. Tyre tread: rotational animation.
0402. Tyre tread: heat coloration.
0403. Tyre tread: rubber deformation.
0404. Tyre tread: dirt pickup.
0405. Tyre tread: accurate scale.
0406. Sidewalls: rotational animation.
0407. Sidewalls: heat coloration.
0408. Sidewalls: rubber deformation.
0409. Sidewalls: dirt pickup.
0410. Sidewalls: accurate scale.
0411. Rims: rotational animation.
0412. Rims: heat coloration.
0413. Rims: rubber deformation.
0414. Rims: dirt pickup.
0415. Rims: accurate scale.
0416. Brake discs: rotational animation.
0417. Brake discs: heat coloration.
0418. Brake discs: rubber deformation.
0419. Brake discs: dirt pickup.
0420. Brake discs: accurate scale.
0421. Brake calipers: rotational animation.
0422. Brake calipers: heat coloration.
0423. Brake calipers: rubber deformation.
0424. Brake calipers: dirt pickup.
0425. Brake calipers: accurate scale.
0426. Wheel nuts: rotational animation.
0427. Wheel nuts: heat coloration.
0428. Wheel nuts: rubber deformation.
0429. Wheel nuts: dirt pickup.
0430. Wheel nuts: accurate scale.
0431. Valve stems: rotational animation.
0432. Valve stems: heat coloration.
0433. Valve stems: rubber deformation.
0434. Valve stems: dirt pickup.
0435. Valve stems: accurate scale.
0436. Wheel hubs: rotational animation.
0437. Wheel hubs: heat coloration.
0438. Wheel hubs: rubber deformation.
0439. Wheel hubs: dirt pickup.
0440. Wheel hubs: accurate scale.

## Vehicle physics
0441. Mass distribution: tunable per-car values.
0442. Mass distribution: fixed-step simulation.
0443. Mass distribution: reproducible behavior.
0444. Mass distribution: telemetry exposure.
0445. Mass distribution: validated handling response.
0446. Center of gravity: tunable per-car values.
0447. Center of gravity: fixed-step simulation.
0448. Center of gravity: reproducible behavior.
0449. Center of gravity: telemetry exposure.
0450. Center of gravity: validated handling response.
0451. Weight transfer: tunable per-car values.
0452. Weight transfer: fixed-step simulation.
0453. Weight transfer: reproducible behavior.
0454. Weight transfer: telemetry exposure.
0455. Weight transfer: validated handling response.
0456. Yaw response: tunable per-car values.
0457. Yaw response: fixed-step simulation.
0458. Yaw response: reproducible behavior.
0459. Yaw response: telemetry exposure.
0460. Yaw response: validated handling response.
0461. Roll response: tunable per-car values.
0462. Roll response: fixed-step simulation.
0463. Roll response: reproducible behavior.
0464. Roll response: telemetry exposure.
0465. Roll response: validated handling response.
0466. Pitch response: tunable per-car values.
0467. Pitch response: fixed-step simulation.
0468. Pitch response: reproducible behavior.
0469. Pitch response: telemetry exposure.
0470. Pitch response: validated handling response.
0471. Inertia: tunable per-car values.
0472. Inertia: fixed-step simulation.
0473. Inertia: reproducible behavior.
0474. Inertia: telemetry exposure.
0475. Inertia: validated handling response.
0476. Grip transitions: tunable per-car values.
0477. Grip transitions: fixed-step simulation.
0478. Grip transitions: reproducible behavior.
0479. Grip transitions: telemetry exposure.
0480. Grip transitions: validated handling response.

## Tyre simulation
0481. Longitudinal grip: load sensitivity.
0482. Longitudinal grip: surface sensitivity.
0483. Longitudinal grip: weather sensitivity.
0484. Longitudinal grip: temperature windows.
0485. Longitudinal grip: progressive loss of grip.
0486. Lateral grip: load sensitivity.
0487. Lateral grip: surface sensitivity.
0488. Lateral grip: weather sensitivity.
0489. Lateral grip: temperature windows.
0490. Lateral grip: progressive loss of grip.
0491. Slip angle: load sensitivity.
0492. Slip angle: surface sensitivity.
0493. Slip angle: weather sensitivity.
0494. Slip angle: temperature windows.
0495. Slip angle: progressive loss of grip.
0496. Slip ratio: load sensitivity.
0497. Slip ratio: surface sensitivity.
0498. Slip ratio: weather sensitivity.
0499. Slip ratio: temperature windows.
0500. Slip ratio: progressive loss of grip.
0501. Tyre temperature: load sensitivity.
0502. Tyre temperature: surface sensitivity.
0503. Tyre temperature: weather sensitivity.
0504. Tyre temperature: temperature windows.
0505. Tyre temperature: progressive loss of grip.
0506. Tyre pressure: load sensitivity.
0507. Tyre pressure: surface sensitivity.
0508. Tyre pressure: weather sensitivity.
0509. Tyre pressure: temperature windows.
0510. Tyre pressure: progressive loss of grip.
0511. Wear: load sensitivity.
0512. Wear: surface sensitivity.
0513. Wear: weather sensitivity.
0514. Wear: temperature windows.
0515. Wear: progressive loss of grip.
0516. Flat-spot effects: load sensitivity.
0517. Flat-spot effects: surface sensitivity.
0518. Flat-spot effects: weather sensitivity.
0519. Flat-spot effects: temperature windows.
0520. Flat-spot effects: progressive loss of grip.

## Suspension and chassis
0521. Springs: independent wheel movement.
0522. Springs: adjustable setup values.
0523. Springs: realistic travel limits.
0524. Springs: bump response.
0525. Springs: kerb response.
0526. Dampers: independent wheel movement.
0527. Dampers: adjustable setup values.
0528. Dampers: realistic travel limits.
0529. Dampers: bump response.
0530. Dampers: kerb response.
0531. Bump stops: independent wheel movement.
0532. Bump stops: adjustable setup values.
0533. Bump stops: realistic travel limits.
0534. Bump stops: bump response.
0535. Bump stops: kerb response.
0536. Anti-roll bars: independent wheel movement.
0537. Anti-roll bars: adjustable setup values.
0538. Anti-roll bars: realistic travel limits.
0539. Anti-roll bars: bump response.
0540. Anti-roll bars: kerb response.
0541. Wishbones: independent wheel movement.
0542. Wishbones: adjustable setup values.
0543. Wishbones: realistic travel limits.
0544. Wishbones: bump response.
0545. Wishbones: kerb response.
0546. Uprights: independent wheel movement.
0547. Uprights: adjustable setup values.
0548. Uprights: realistic travel limits.
0549. Uprights: bump response.
0550. Uprights: kerb response.
0551. Steering rack: independent wheel movement.
0552. Steering rack: adjustable setup values.
0553. Steering rack: realistic travel limits.
0554. Steering rack: bump response.
0555. Steering rack: kerb response.
0556. Chassis flex: independent wheel movement.
0557. Chassis flex: adjustable setup values.
0558. Chassis flex: realistic travel limits.
0559. Chassis flex: bump response.
0560. Chassis flex: kerb response.

## Aerodynamics
0561. Front splitter: speed-dependent downforce.
0562. Front splitter: drag modeling.
0563. Front splitter: ride-height sensitivity.
0564. Front splitter: yaw sensitivity.
0565. Front splitter: adjustable aero balance.
0566. Rear diffuser: speed-dependent downforce.
0567. Rear diffuser: drag modeling.
0568. Rear diffuser: ride-height sensitivity.
0569. Rear diffuser: yaw sensitivity.
0570. Rear diffuser: adjustable aero balance.
0571. Rear wing: speed-dependent downforce.
0572. Rear wing: drag modeling.
0573. Rear wing: ride-height sensitivity.
0574. Rear wing: yaw sensitivity.
0575. Rear wing: adjustable aero balance.
0576. Underfloor: speed-dependent downforce.
0577. Underfloor: drag modeling.
0578. Underfloor: ride-height sensitivity.
0579. Underfloor: yaw sensitivity.
0580. Underfloor: adjustable aero balance.
0581. Air vents: speed-dependent downforce.
0582. Air vents: drag modeling.
0583. Air vents: ride-height sensitivity.
0584. Air vents: yaw sensitivity.
0585. Air vents: adjustable aero balance.
0586. Brake ducts: speed-dependent downforce.
0587. Brake ducts: drag modeling.
0588. Brake ducts: ride-height sensitivity.
0589. Brake ducts: yaw sensitivity.
0590. Brake ducts: adjustable aero balance.
0591. Body airflow: speed-dependent downforce.
0592. Body airflow: drag modeling.
0593. Body airflow: ride-height sensitivity.
0594. Body airflow: yaw sensitivity.
0595. Body airflow: adjustable aero balance.
0596. Open-wheel wings: speed-dependent downforce.
0597. Open-wheel wings: drag modeling.
0598. Open-wheel wings: ride-height sensitivity.
0599. Open-wheel wings: yaw sensitivity.
0600. Open-wheel wings: adjustable aero balance.

## Powertrain and drivetrain
0601. Engine: per-car torque curves.
0602. Engine: gear-specific ratios.
0603. Engine: thermal behavior.
0604. Engine: mechanical losses.
0605. Engine: configurable tuning.
0606. Turbocharger: per-car torque curves.
0607. Turbocharger: gear-specific ratios.
0608. Turbocharger: thermal behavior.
0609. Turbocharger: mechanical losses.
0610. Turbocharger: configurable tuning.
0611. Supercharger: per-car torque curves.
0612. Supercharger: gear-specific ratios.
0613. Supercharger: thermal behavior.
0614. Supercharger: mechanical losses.
0615. Supercharger: configurable tuning.
0616. Clutch: per-car torque curves.
0617. Clutch: gear-specific ratios.
0618. Clutch: thermal behavior.
0619. Clutch: mechanical losses.
0620. Clutch: configurable tuning.
0621. Gearbox: per-car torque curves.
0622. Gearbox: gear-specific ratios.
0623. Gearbox: thermal behavior.
0624. Gearbox: mechanical losses.
0625. Gearbox: configurable tuning.
0626. Differential: per-car torque curves.
0627. Differential: gear-specific ratios.
0628. Differential: thermal behavior.
0629. Differential: mechanical losses.
0630. Differential: configurable tuning.
0631. Driveshaft: per-car torque curves.
0632. Driveshaft: gear-specific ratios.
0633. Driveshaft: thermal behavior.
0634. Driveshaft: mechanical losses.
0635. Driveshaft: configurable tuning.
0636. Exhaust: per-car torque curves.
0637. Exhaust: gear-specific ratios.
0638. Exhaust: thermal behavior.
0639. Exhaust: mechanical losses.
0640. Exhaust: configurable tuning.

## Brakes and controls
0641. Brake pedal: progressive input response.
0642. Brake pedal: temperature behavior.
0643. Brake pedal: adjustable intervention.
0644. Brake pedal: clear feedback.
0645. Brake pedal: calibrated control ranges.
0646. Brake discs: progressive input response.
0647. Brake discs: temperature behavior.
0648. Brake discs: adjustable intervention.
0649. Brake discs: clear feedback.
0650. Brake discs: calibrated control ranges.
0651. Brake pads: progressive input response.
0652. Brake pads: temperature behavior.
0653. Brake pads: adjustable intervention.
0654. Brake pads: clear feedback.
0655. Brake pads: calibrated control ranges.
0656. Abs: progressive input response.
0657. Abs: temperature behavior.
0658. Abs: adjustable intervention.
0659. Abs: clear feedback.
0660. Abs: calibrated control ranges.
0661. Traction control: progressive input response.
0662. Traction control: temperature behavior.
0663. Traction control: adjustable intervention.
0664. Traction control: clear feedback.
0665. Traction control: calibrated control ranges.
0666. Steering assist: progressive input response.
0667. Steering assist: temperature behavior.
0668. Steering assist: adjustable intervention.
0669. Steering assist: clear feedback.
0670. Steering assist: calibrated control ranges.
0671. Launch control: progressive input response.
0672. Launch control: temperature behavior.
0673. Launch control: adjustable intervention.
0674. Launch control: clear feedback.
0675. Launch control: calibrated control ranges.
0676. Pit limiter: progressive input response.
0677. Pit limiter: temperature behavior.
0678. Pit limiter: adjustable intervention.
0679. Pit limiter: clear feedback.
0680. Pit limiter: calibrated control ranges.

## Damage and wear
0681. Front bodywork: visual damage states.
0682. Front bodywork: performance consequences.
0683. Front bodywork: repair options.
0684. Front bodywork: persistent wear.
0685. Front bodywork: safe reset behavior.
0686. Rear bodywork: visual damage states.
0687. Rear bodywork: performance consequences.
0688. Rear bodywork: repair options.
0689. Rear bodywork: persistent wear.
0690. Rear bodywork: safe reset behavior.
0691. Side panels: visual damage states.
0692. Side panels: performance consequences.
0693. Side panels: repair options.
0694. Side panels: persistent wear.
0695. Side panels: safe reset behavior.
0696. Windscreen: visual damage states.
0697. Windscreen: performance consequences.
0698. Windscreen: repair options.
0699. Windscreen: persistent wear.
0700. Windscreen: safe reset behavior.
0701. Suspension: visual damage states.
0702. Suspension: performance consequences.
0703. Suspension: repair options.
0704. Suspension: persistent wear.
0705. Suspension: safe reset behavior.
0706. Wheels: visual damage states.
0707. Wheels: performance consequences.
0708. Wheels: repair options.
0709. Wheels: persistent wear.
0710. Wheels: safe reset behavior.
0711. Radiators: visual damage states.
0712. Radiators: performance consequences.
0713. Radiators: repair options.
0714. Radiators: persistent wear.
0715. Radiators: safe reset behavior.
0716. Aerodynamic parts: visual damage states.
0717. Aerodynamic parts: performance consequences.
0718. Aerodynamic parts: repair options.
0719. Aerodynamic parts: persistent wear.
0720. Aerodynamic parts: safe reset behavior.

## Sound design
0721. Engine idle: layered recordings.
0722. Engine idle: load-dependent pitch.
0723. Engine idle: distance attenuation.
0724. Engine idle: interior and exterior mix.
0725. Engine idle: seamless transitions.
0726. Engine acceleration: layered recordings.
0727. Engine acceleration: load-dependent pitch.
0728. Engine acceleration: distance attenuation.
0729. Engine acceleration: interior and exterior mix.
0730. Engine acceleration: seamless transitions.
0731. Engine overrun: layered recordings.
0732. Engine overrun: load-dependent pitch.
0733. Engine overrun: distance attenuation.
0734. Engine overrun: interior and exterior mix.
0735. Engine overrun: seamless transitions.
0736. Gear shifts: layered recordings.
0737. Gear shifts: load-dependent pitch.
0738. Gear shifts: distance attenuation.
0739. Gear shifts: interior and exterior mix.
0740. Gear shifts: seamless transitions.
0741. Turbo spool: layered recordings.
0742. Turbo spool: load-dependent pitch.
0743. Turbo spool: distance attenuation.
0744. Turbo spool: interior and exterior mix.
0745. Turbo spool: seamless transitions.
0746. Exhaust pops: layered recordings.
0747. Exhaust pops: load-dependent pitch.
0748. Exhaust pops: distance attenuation.
0749. Exhaust pops: interior and exterior mix.
0750. Exhaust pops: seamless transitions.
0751. Tyre scrub: layered recordings.
0752. Tyre scrub: load-dependent pitch.
0753. Tyre scrub: distance attenuation.
0754. Tyre scrub: interior and exterior mix.
0755. Tyre scrub: seamless transitions.
0756. Wind noise: layered recordings.
0757. Wind noise: load-dependent pitch.
0758. Wind noise: distance attenuation.
0759. Wind noise: interior and exterior mix.
0760. Wind noise: seamless transitions.

## Cameras and replay
0761. Chase camera: adjustable field of view.
0762. Chase camera: smooth damping.
0763. Chase camera: correct camera clipping.
0764. Chase camera: per-car positioning.
0765. Chase camera: replay synchronization.
0766. Bumper camera: adjustable field of view.
0767. Bumper camera: smooth damping.
0768. Bumper camera: correct camera clipping.
0769. Bumper camera: per-car positioning.
0770. Bumper camera: replay synchronization.
0771. Bonnet camera: adjustable field of view.
0772. Bonnet camera: smooth damping.
0773. Bonnet camera: correct camera clipping.
0774. Bonnet camera: per-car positioning.
0775. Bonnet camera: replay synchronization.
0776. Cockpit camera: adjustable field of view.
0777. Cockpit camera: smooth damping.
0778. Cockpit camera: correct camera clipping.
0779. Cockpit camera: per-car positioning.
0780. Cockpit camera: replay synchronization.
0781. Wheel camera: adjustable field of view.
0782. Wheel camera: smooth damping.
0783. Wheel camera: correct camera clipping.
0784. Wheel camera: per-car positioning.
0785. Wheel camera: replay synchronization.
0786. Trackside camera: adjustable field of view.
0787. Trackside camera: smooth damping.
0788. Trackside camera: correct camera clipping.
0789. Trackside camera: per-car positioning.
0790. Trackside camera: replay synchronization.
0791. Replay camera: adjustable field of view.
0792. Replay camera: smooth damping.
0793. Replay camera: correct camera clipping.
0794. Replay camera: per-car positioning.
0795. Replay camera: replay synchronization.
0796. Photo camera: adjustable field of view.
0797. Photo camera: smooth damping.
0798. Photo camera: correct camera clipping.
0799. Photo camera: per-car positioning.
0800. Photo camera: replay synchronization.

## Race AI
0801. Opponent pace: difficulty scaling.
0802. Opponent pace: consistent decision-making.
0803. Opponent pace: collision avoidance.
0804. Opponent pace: personality variation.
0805. Opponent pace: skill-based mistakes.
0806. Overtaking: difficulty scaling.
0807. Overtaking: consistent decision-making.
0808. Overtaking: collision avoidance.
0809. Overtaking: personality variation.
0810. Overtaking: skill-based mistakes.
0811. Defending: difficulty scaling.
0812. Defending: consistent decision-making.
0813. Defending: collision avoidance.
0814. Defending: personality variation.
0815. Defending: skill-based mistakes.
0816. Corner entry: difficulty scaling.
0817. Corner entry: consistent decision-making.
0818. Corner entry: collision avoidance.
0819. Corner entry: personality variation.
0820. Corner entry: skill-based mistakes.
0821. Corner exit: difficulty scaling.
0822. Corner exit: consistent decision-making.
0823. Corner exit: collision avoidance.
0824. Corner exit: personality variation.
0825. Corner exit: skill-based mistakes.
0826. Traffic awareness: difficulty scaling.
0827. Traffic awareness: consistent decision-making.
0828. Traffic awareness: collision avoidance.
0829. Traffic awareness: personality variation.
0830. Traffic awareness: skill-based mistakes.
0831. Pit strategy: difficulty scaling.
0832. Pit strategy: consistent decision-making.
0833. Pit strategy: collision avoidance.
0834. Pit strategy: personality variation.
0835. Pit strategy: skill-based mistakes.
0836. Wet-weather driving: difficulty scaling.
0837. Wet-weather driving: consistent decision-making.
0838. Wet-weather driving: collision avoidance.
0839. Wet-weather driving: personality variation.
0840. Wet-weather driving: skill-based mistakes.

## Race systems and rules
0841. Rolling starts: configurable rules.
0842. Rolling starts: clear visual signals.
0843. Rolling starts: accurate timing.
0844. Rolling starts: reliable state transitions.
0845. Rolling starts: event logging.
0846. Standing starts: configurable rules.
0847. Standing starts: clear visual signals.
0848. Standing starts: accurate timing.
0849. Standing starts: reliable state transitions.
0850. Standing starts: event logging.
0851. Qualifying: configurable rules.
0852. Qualifying: clear visual signals.
0853. Qualifying: accurate timing.
0854. Qualifying: reliable state transitions.
0855. Qualifying: event logging.
0856. Practice sessions: configurable rules.
0857. Practice sessions: clear visual signals.
0858. Practice sessions: accurate timing.
0859. Practice sessions: reliable state transitions.
0860. Practice sessions: event logging.
0861. Pit stops: configurable rules.
0862. Pit stops: clear visual signals.
0863. Pit stops: accurate timing.
0864. Pit stops: reliable state transitions.
0865. Pit stops: event logging.
0866. Penalties: configurable rules.
0867. Penalties: clear visual signals.
0868. Penalties: accurate timing.
0869. Penalties: reliable state transitions.
0870. Penalties: event logging.
0871. Yellow flags: configurable rules.
0872. Yellow flags: clear visual signals.
0873. Yellow flags: accurate timing.
0874. Yellow flags: reliable state transitions.
0875. Yellow flags: event logging.
0876. Finish procedures: configurable rules.
0877. Finish procedures: clear visual signals.
0878. Finish procedures: accurate timing.
0879. Finish procedures: reliable state transitions.
0880. Finish procedures: event logging.

## Garage and customization
0881. Car selection: preview before applying.
0882. Car selection: per-car save slots.
0883. Car selection: clear setup descriptions.
0884. Car selection: reset to defaults.
0885. Car selection: online-safe validation.
0886. Paint colors: preview before applying.
0887. Paint colors: per-car save slots.
0888. Paint colors: clear setup descriptions.
0889. Paint colors: reset to defaults.
0890. Paint colors: online-safe validation.
0891. Liveries: preview before applying.
0892. Liveries: per-car save slots.
0893. Liveries: clear setup descriptions.
0894. Liveries: reset to defaults.
0895. Liveries: online-safe validation.
0896. Wheel options: preview before applying.
0897. Wheel options: per-car save slots.
0898. Wheel options: clear setup descriptions.
0899. Wheel options: reset to defaults.
0900. Wheel options: online-safe validation.
0901. Tyre compounds: preview before applying.
0902. Tyre compounds: per-car save slots.
0903. Tyre compounds: clear setup descriptions.
0904. Tyre compounds: reset to defaults.
0905. Tyre compounds: online-safe validation.
0906. Suspension setup: preview before applying.
0907. Suspension setup: per-car save slots.
0908. Suspension setup: clear setup descriptions.
0909. Suspension setup: reset to defaults.
0910. Suspension setup: online-safe validation.
0911. Gear ratios: preview before applying.
0912. Gear ratios: per-car save slots.
0913. Gear ratios: clear setup descriptions.
0914. Gear ratios: reset to defaults.
0915. Gear ratios: online-safe validation.
0916. Aero setup: preview before applying.
0917. Aero setup: per-car save slots.
0918. Aero setup: clear setup descriptions.
0919. Aero setup: reset to defaults.
0920. Aero setup: online-safe validation.

## HUD and menus
0921. Speedometer: scalable layout.
0922. Speedometer: legible typography.
0923. Speedometer: safe-area support.
0924. Speedometer: minimal obstruction.
0925. Speedometer: customizable visibility.
0926. Tachometer: scalable layout.
0927. Tachometer: legible typography.
0928. Tachometer: safe-area support.
0929. Tachometer: minimal obstruction.
0930. Tachometer: customizable visibility.
0931. Gear indicator: scalable layout.
0932. Gear indicator: legible typography.
0933. Gear indicator: safe-area support.
0934. Gear indicator: minimal obstruction.
0935. Gear indicator: customizable visibility.
0936. Lap timer: scalable layout.
0937. Lap timer: legible typography.
0938. Lap timer: safe-area support.
0939. Lap timer: minimal obstruction.
0940. Lap timer: customizable visibility.
0941. Delta display: scalable layout.
0942. Delta display: legible typography.
0943. Delta display: safe-area support.
0944. Delta display: minimal obstruction.
0945. Delta display: customizable visibility.
0946. Tyre display: scalable layout.
0947. Tyre display: legible typography.
0948. Tyre display: safe-area support.
0949. Tyre display: minimal obstruction.
0950. Tyre display: customizable visibility.
0951. Fuel display: scalable layout.
0952. Fuel display: legible typography.
0953. Fuel display: safe-area support.
0954. Fuel display: minimal obstruction.
0955. Fuel display: customizable visibility.
0956. Damage display: scalable layout.
0957. Damage display: legible typography.
0958. Damage display: safe-area support.
0959. Damage display: minimal obstruction.
0960. Damage display: customizable visibility.

## Performance and reliability
0961. Asset streaming: profiling tools.
0962. Asset streaming: graceful fallback.
0963. Asset streaming: deterministic tests.
0964. Asset streaming: memory budgets.
0965. Asset streaming: device diagnostics.
0966. Texture memory: profiling tools.
0967. Texture memory: graceful fallback.
0968. Texture memory: deterministic tests.
0969. Texture memory: memory budgets.
0970. Texture memory: device diagnostics.
0971. Shader compilation: profiling tools.
0972. Shader compilation: graceful fallback.
0973. Shader compilation: deterministic tests.
0974. Shader compilation: memory budgets.
0975. Shader compilation: device diagnostics.
0976. Physics timing: profiling tools.
0977. Physics timing: graceful fallback.
0978. Physics timing: deterministic tests.
0979. Physics timing: memory budgets.
0980. Physics timing: device diagnostics.
0981. Frame pacing: profiling tools.
0982. Frame pacing: graceful fallback.
0983. Frame pacing: deterministic tests.
0984. Frame pacing: memory budgets.
0985. Frame pacing: device diagnostics.
0986. Save data: profiling tools.
0987. Save data: graceful fallback.
0988. Save data: deterministic tests.
0989. Save data: memory budgets.
0990. Save data: device diagnostics.
0991. Network recovery: profiling tools.
0992. Network recovery: graceful fallback.
0993. Network recovery: deterministic tests.
0994. Network recovery: memory budgets.
0995. Network recovery: device diagnostics.
0996. Crash reporting: profiling tools.
0997. Crash reporting: graceful fallback.
0998. Crash reporting: deterministic tests.
0999. Crash reporting: memory budgets.
1000. Crash reporting: device diagnostics.
