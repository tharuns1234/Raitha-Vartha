package com.raithavarta.utils

import com.raithavarta.data.model.CategoryEntity
import com.raithavarta.data.model.FarmingTipEntity
import com.raithavarta.data.model.StoryEntity

object DummyData {
    val categories = listOf(
        CategoryEntity(
            nameEn = "Paddy", nameKn = "ಭತ್ತ",
            descriptionEn = "Rice is the primary staple food crop of Karnataka, grown in diverse agro-climatic zones.",
            descriptionKn = "ಭತ್ತವು ಕರ್ನಾಟಕದ ಪ್ರಮುಖ ಆಹಾರ ಬೆಳೆಯಾಗಿದ್ದು, ವಿವಿಧ ಹವಾಮಾನ ವಲಯಗಳಲ್ಲಿ ಬೆಳೆಯಲಾಗುತ್ತದೆ.",
            imageUrl = "https://images.unsplash.com/photo-1536627217140-781566911684",
            soilEn = "Clayey or loamy soils that can retain water are ideal.",
            soilKn = "ನೀರನ್ನು ಹಿಡಿದಿಟ್ಟುಕೊಳ್ಳುವ ಜೇಡಿಮಣ್ಣು ಅಥವಾ ಕೆಂಪು ಮಣ್ಣು ಸೂಕ್ತ.",
            weatherEn = "Tropical climate with temperatures between 20°C and 35°C.",
            weatherKn = "೨೦°C ನಿಂದ ೩೫°C ತಾಪಮಾನವಿರುವ ಉಷ್ಣವಲಯದ ಹವಾಮಾನ.",
            waterEn = "Stagnant water of 2-5 cm depth is required during the growing stage.",
            waterKn = "ಬೆಳವಣಿಗೆಯ ಹಂತದಲ್ಲಿ ೨-೫ ಸೆಂ.ಮೀ ನಿಂತ ನೀರಿನ ಅಗತ್ಯವಿದೆ.",
            fertilizerEn = "Urea, Super Phosphate, and Potash in 40:20:20 ratio.",
            fertilizerKn = "ಯೂರಿಯಾ, ಸೂಪರ್ ಫಾಸ್ಫೇಟ್ ಮತ್ತು ಪೊಟ್ಯಾಶ್ ೪೦:೨೦:೨೦ ಅನುಪಾತದಲ್ಲಿ.",
            pestEn = "Stem borer and Leaf folder are common pests.",
            pestKn = "ಕಾಂಡ ಕೊರಕ ಮತ್ತು ಎಲೆ ಸುರುಳಿ ಹುಳು ಸಾಮಾನ್ಯ ಕೀಟಗಳು.",
            harvestEn = "Harvest when 80% of the grains turn golden yellow.",
            harvestKn = "ಶೇ. ೮೦ ರಷ್ಟು ಕಾಳುಗಳು ಬಂಗಾರದ ಬಣ್ಣಕ್ಕೆ ಬಂದಾಗ ಕೊಯ್ಲು ಮಾಡಿ.",
            marketEn = "APMC markets and government procurement centers.",
            marketKn = "ಎಪಿಎಂಸಿ ಮಾರುಕಟ್ಟೆಗಳು ಮತ್ತು ಸರ್ಕಾರಿ ಖರೀದಿ ಕೇಂದ್ರಗಳು.",
            organicEn = "Use green manure like Dhaincha or Sunnhemp.",
            organicKn = "ಧೈಂಚಾ ಅಥವಾ ಸಣಬಿನಂತಹ ಹಸಿರು ಗೊಬ್ಬರವನ್ನು ಬಳಸಿ.",
            districtsEn = "Raichur, Mandya, Shimoga, Davanagere.",
            districtsKn = "ರಾಯಚೂರು, ಮಂಡ್ಯ, ಶಿವಮೊಗ್ಗ, ದಾವಣಗೆರೆ."
        ),
        CategoryEntity(
            nameEn = "Areca Nut", nameKn = "ಅಡಿಕೆ",
            descriptionEn = "Major commercial crop in coastal and hilly regions of Karnataka.",
            descriptionKn = "ಕರ್ನಾಟಕದ ಕರಾವಳಿ ಮತ್ತು ಮಲೆನಾಡು ಪ್ರದೇಶಗಳ ಪ್ರಮುಖ ವಾಣಿಜ್ಯ ಬೆಳೆ.",
            imageUrl = "https://images.unsplash.com/photo-1597916829826-02e5bb4a54e0",
            soilEn = "Deep, well-drained red loamy or lateritic soils.",
            soilKn = "ಆಳವಾದ, ಬಸಿದುಹೋಗುವ ಕೆಂಪು ಮಣ್ಣು ಅಥವಾ ಲ್ಯಾಟರೈಟ್ ಮಣ್ಣು.",
            weatherEn = "Humid climate with 15°C to 35°C temperature.",
            weatherKn = "೧೫°C ನಿಂದ ೩೫°C ತಾಪಮಾನವಿರುವ ಆರ್ದ್ರ ಹವಾಮಾನ.",
            waterEn = "Regular irrigation is needed during summer months.",
            waterKn = "ಬೇಸಿಗೆಯ ತಿಂಗಳುಗಳಲ್ಲಿ ನಿಯಮಿತ ನೀರಾವರಿ ಅಗತ್ಯ.",
            fertilizerEn = "100g N, 40g P, and 140g K per palm per year.",
            fertilizerKn = "ಪ್ರತಿ ಮರಕ್ಕೆ ವರ್ಷಕ್ಕೆ ೧೦೦ ಗ್ರಾಂ ಸಾರಜನಕ, ೪೦ ಗ್ರಾಂ ರಂಜಕ ಮತ್ತು ೧೪೦ ಗ್ರಾಂ ಪೊಟ್ಯಾಶ್.",
            pestEn = "Root grub and Spindle bug are major concerns.",
            pestKn = "ಬೇರು ಹುಳು ಮತ್ತು ಸುಳಿ ರೋಗ ಪ್ರಮುಖ ಸಮಸ್ಯೆಗಳು.",
            harvestEn = "Harvest when the nut is fully ripe (orange-red).",
            harvestKn = "ಅಡಿಕೆ ಸಂಪೂರ್ಣವಾಗಿ ಹಣ್ಣಾದಾಗ (ಕಿತ್ತಳೆ-ಕೆಂಪು) ಕೊಯ್ಲು ಮಾಡಿ.",
            marketEn = "CAMPCO and local areca cooperative societies.",
            marketKn = "ಕ್ಯಾಂಪ್ಕೋ ಮತ್ತು ಸ್ಥಳೀಯ ಅಡಿಕೆ ಸಹಕಾರ ಸಂಘಗಳು.",
            organicEn = "Apply neem cake and compost regularly.",
            organicKn = "ಬೇವಿನ ಹಿಂಡಿ ಮತ್ತು ಕಾಂಪೋಸ್ಟ್ ಅನ್ನು ನಿಯಮಿತವಾಗಿ ಅನ್ವಯಿಸಿ.",
            districtsEn = "Shimoga, Chikmagalur, South Kannada, Uttara Kannada.",
            districtsKn = "ಶಿವಮೊಗ್ಗ, ಚಿಕ್ಕಮಗಳೂರು, ದಕ್ಷಿಣ ಕನ್ನಡ, ಉತ್ತರ ಕನ್ನಡ."
        ),
        CategoryEntity(
            nameEn = "Coconut", nameKn = "ತೆಂಗು",
            descriptionEn = "Known as 'Kalpavriksha', it is a versatile crop providing oil, water, and fiber.",
            descriptionKn = "ಕಲ್ಪವೃಕ್ಷ ಎಂದು ಕರೆಯಲ್ಪಡುವ ಇದು ಎಣ್ಣೆ, ನೀರು ಮತ್ತು ನಾರನ್ನು ನೀಡುವ ಬಹುಮುಖ ಬೆಳೆಯಾಗಿದೆ.",
            imageUrl = "https://images.unsplash.com/photo-1589923188900-85dae523342b",
            soilEn = "Sandy loamy or alluvial soils with good drainage.",
            soilKn = "ಉತ್ತಮ ನೀರು ಬಸಿದುಹೋಗುವ ಮರಳು ಮಿಶ್ರಿತ ಕೆಂಪು ಮಣ್ಣು.",
            weatherEn = "Tropical climate with mean annual temperature of 27°C.",
            weatherKn = "ಸರಾಸರಿ ವಾರ್ಷಿಕ ೨೭°C ತಾಪಮಾನವಿರುವ ಉಷ್ಣವಲಯದ ಹವಾಮಾನ.",
            waterEn = "Drip irrigation is highly recommended for better yield.",
            waterKn = "ಉತ್ತಮ ಇಳುವರಿಗಾಗಿ ಹನಿ ನೀರಾವರಿಯನ್ನು ಶಿಫಾರಸು ಮಾಡಲಾಗಿದೆ.",
            fertilizerEn = "500g N, 320g P, and 1200g K per palm annually.",
            fertilizerKn = "ಪ್ರತಿ ಮರಕ್ಕೆ ವಾರ್ಷಿಕ ೫೦೦ ಗ್ರಾಂ ಸಾರಜನಕ, ೩೨೦ ಗ್ರಾಂ ರಂಜಕ ಮತ್ತು ೧೨೦೦ ಗ್ರಾಂ ಪೊಟ್ಯಾಶ್.",
            pestEn = "Rhinoceros beetle and Red palm weevil.",
            pestKn = "ಕೊಂಬು ಜೀರುಂಡೆ ಮತ್ತು ಕೆಂಪು ಮೂತಿ ಹುಳು.",
            harvestEn = "Harvest nuts at 12 months for copra and oil.",
            harvestKn = "ಕೊಬ್ಬರಿ ಮತ್ತು ಎಣ್ಣೆಗಾಗಿ ೧೨ ತಿಂಗಳ ಹಣ್ಣಾದ ಕಾಯಿಗಳನ್ನು ಕೊಯ್ಲು ಮಾಡಿ.",
            marketEn = "Local markets and APMC copra centers.",
            marketKn = "ಸ್ಥಳೀಯ ಮಾರುಕಟ್ಟೆಗಳು ಮತ್ತು ಎಪಿಎಂಸಿ ಕೊಬ್ಬರಿ ಕೇಂದ್ರಗಳು.",
            organicEn = "Mulch with coconut husks and green leaves.",
            organicKn = "ತೆಂಗಿನ ಸಿಪ್ಪೆ ಮತ್ತು ಹಸಿರು ಎಲೆಗಳಿಂದ ಹೊದಿಕೆ ಮಾಡಿ.",
            districtsEn = "Tumkur, Hassan, Chikmagalur, Chitradurga.",
            districtsKn = "ತುಮಕೂರು, ಹಾಸನ, ಚಿಕ್ಕಮಗಳೂರು, ಚಿತ್ರದುರ್ಗ."
        ),
        CategoryEntity(
            nameEn = "Tomato", nameKn = "ಟೊಮಾಟೊ",
            descriptionEn = "High-value vegetable crop with consistent market demand.",
            descriptionKn = "ಸ್ಥಿರ ಮಾರುಕಟ್ಟೆ ಬೇಡಿಕೆಯಿರುವ ಹೆಚ್ಚಿನ ಮೌಲ್ಯದ ತರಕಾರಿ ಬೆಳೆ.",
            imageUrl = "https://images.unsplash.com/photo-1592841200221-a6898f307bac",
            soilEn = "Well-drained sandy loam rich in organic matter.",
            soilKn = "ಸಾವಯವ ಅಂಶಗಳಿಂದ ಕೂಡಿದ ಉತ್ತಮ ನೀರು ಬಸಿದುಹೋಗುವ ಮರಳು ಮಿಶ್ರಿತ ಕೆಂಪು ಮಣ್ಣು.",
            weatherEn = "Warm weather with temperatures between 18°C and 27°C.",
            weatherKn = "೧೮°C ನಿಂದ ೨೭°C ತಾಪಮಾನವಿರುವ ಬೆಚ್ಚನೆಯ ಹವಾಮಾನ.",
            waterEn = "Regular irrigation, especially during flowering and fruit set.",
            waterKn = "ಹೂಬಿಡುವ ಮತ್ತು ಕಾಯಿ ಕಟ್ಟುವ ಹಂತದಲ್ಲಿ ನಿಯಮಿತ ನೀರಾವರಿ.",
            fertilizerEn = "100kg N, 60kg P, and 60kg K per hectare.",
            fertilizerKn = "ಪ್ರತಿ ಹೆಕ್ಟೇರ್‌ಗೆ ೧೦೦ ಕೆಜಿ ಸಾರಜನಕ, ೬೦ ಕೆಜಿ ರಂಜಕ ಮತ್ತು ೬೦ ಕೆಜಿ ಪೊಟ್ಯಾಶ್.",
            pestEn = "Fruit borer and Whitefly are common.",
            pestKn = "ಹಣ್ಣು ಕೊರಕ ಮತ್ತು ಬಿಳಿ ನೊಣಗಳು ಸಾಮಾನ್ಯ.",
            harvestEn = "Harvest when fruits turn reddish-pink.",
            harvestKn = "ಹಣ್ಣುಗಳು ಕೆಂಪು-ಗುಲಾಬಿ ಬಣ್ಣಕ್ಕೆ ತಿರುಗಿದಾಗ ಕೊಯ್ಲು ಮಾಡಿ.",
            marketEn = "Local vegetable markets and wholesale hubs like Kolar.",
            marketKn = "ಸ್ಥಳೀಯ ತರಕಾರಿ ಮಾರುಕಟ್ಟೆಗಳು ಮತ್ತು ಕೋಲಾರದಂತಹ ಸಗಟು ಕೇಂದ್ರಗಳು.",
            organicEn = "Use Vermicompost and Jeevamrutha.",
            organicKn = "ಎರೆಗೊಬ್ಬರ ಮತ್ತು ಜೀವಾಮೃತವನ್ನು ಬಳಸಿ.",
            districtsEn = "Kolar, Chikkaballapur, Belagavi, Bangalore.",
            districtsKn = "ಕೋಲಾರ, ಚಿಕ್ಕಬಳ್ಳಾಪುರ, ಬೆಳಗಾವಿ, ಬೆಂಗಳೂರು."
        ),
        CategoryEntity(
            nameEn = "Onion", nameKn = "ಈರುಳ್ಳಿ",
            descriptionEn = "Essential kitchen staple with significant export potential.",
            descriptionKn = "ನೋಂದಾಯಿತ ರಫ್ತು ಸಾಮರ್ಥ್ಯವಿರುವ ಅತ್ಯಗತ್ಯ ಅಡುಗೆ ಮನೆಯ ಪದಾರ್ಥ.",
            imageUrl = "https://images.unsplash.com/photo-1508747703725-719777637510",
            soilEn = "Deep friable loam with good drainage and pH 6.0-7.0.",
            soilKn = "ಉತ್ತಮ ನೀರು ಬಸಿದುಹೋಗುವ ಮತ್ತು ೬.೦-೭.೦ pH ಇರುವ ಆಳವಾದ ಕೆಂಪು ಮಣ್ಣು.",
            weatherEn = "Cool climate during growth, warm during bulb maturity.",
            weatherKn = "ಬೆಳವಣಿಗೆಯ ಸಮಯದಲ್ಲಿ ತಂಪಾದ ಮತ್ತು ಗಡ್ಡೆ ಮಾಗುವಾಗ ಬೆಚ್ಚನೆಯ ಹವಾಮಾನ.",
            waterEn = "Critical stages: bulb formation and enlargement.",
            waterKn = "ಪ್ರಮುಖ ಹಂತಗಳು: ಗಡ್ಡೆ ರಚನೆ ಮತ್ತು ವಿಸ್ತರಣೆ.",
            fertilizerEn = "Apply 100:50:50 kg NPK per hectare.",
            fertilizerKn = "ಪ್ರತಿ ಹೆಕ್ಟೇರ್‌ಗೆ ೧೦೦:೫೦:೫೦ ಕೆಜಿ NPK ಅನ್ವಯಿಸಿ.",
            pestEn = "Thrips and Onion Maggot.",
            pestKn = "ನುಸಿಗಳು ಮತ್ತು ಈರುಳ್ಳಿ ಮ್ಯಾಗಟ್.",
            harvestEn = "Harvest when top neck starts drying and falling.",
            harvestKn = "ಈರುಳ್ಳಿ ಗಿಡದ ಮೇಲ್ಭಾಗ ಒಣಗಿ ಬೀಳಲು ಪ್ರಾರಂಭಿಸಿದಾಗ ಕೊಯ್ಲು ಮಾಡಿ.",
            marketEn = "Bangalore, Davanagere, and Chitradurga markets.",
            marketKn = "ಬೆಂಗಳೂರು, ದಾವಣಗೆರೆ ಮತ್ತು ಚಿತ್ರದುರ್ಗ ಮಾರುಕಟ್ಟೆಗಳು.",
            organicEn = "Application of well-decomposed FYM.",
            organicKn = "ಉತ್ತಮವಾಗಿ ಕೊಳೆತ ಕೊಟ್ಟಿಗೆ ಗೊಬ್ಬರದ ಅನ್ವಯ.",
            districtsEn = "Chitradurga, Bagalkot, Gadag, Davanagere.",
            districtsKn = "ಚಿತ್ರದುರ್ಗ, ಬಾಗಲಕೋಟೆ, ಗದಗ, ದಾವಣಗೆರೆ."
        ),
        CategoryEntity(
            nameEn = "Banana", nameKn = "ಬಾಳೆ",
            descriptionEn = "Major fruit crop providing year-round income to farmers.",
            descriptionKn = "ರೈತರಿಗೆ ವರ್ಷವಿಡೀ ಆದಾಯ ನೀಡುವ ಪ್ರಮುಖ ಹಣ್ಣಿನ ಬೆಳೆ.",
            imageUrl = "https://images.unsplash.com/photo-1528825871115-3581a5387919",
            soilEn = "Deep, well-drained loamy soil rich in organic matter.",
            soilKn = "ಸಾವಯವ ಅಂಶಗಳಿಂದ ಕೂಡಿದ ಆಳವಾದ, ಉತ್ತಮ ನೀರು ಬಸಿದುಹೋಗುವ ಮಣ್ಣು.",
            weatherEn = "Tropical humid climate, 15°C to 35°C.",
            weatherKn = "ಉಷ್ಣವಲಯದ ಆರ್ದ್ರ ಹವಾಮಾನ, ೧೫°C ನಿಂದ ೩೫°C.",
            waterEn = "Requires frequent irrigation, 3-4 days in summer.",
            waterKn = "ಆಗಾಗ್ಗೆ ನೀರಾವರಿ ಅಗತ್ಯವಿದೆ, ಬೇಸಿಗೆಯಲ್ಲಿ ೩-೪ ದಿನಗಳಿಗೊಮ್ಮೆ.",
            fertilizerEn = "200g N, 100g P, and 300g K per plant.",
            fertilizerKn = "ಪ್ರತಿ ಗಿಡಕ್ಕೆ ೨೦೦ ಗ್ರಾಂ ಸಾರಜನಕ, ೧೦೦ ಗ್ರಾಂ ರಂಜಕ ಮತ್ತು ೩೦೦ ಗ್ರಾಂ ಪೊಟ್ಯಾಶ್.",
            pestEn = "Banana stem weevil and Aphids.",
            pestKn = "ಬಾಳೆ ಕಾಂಡ ಕೊರಕ ಮತ್ತು ಜೇನು ನೊಣಗಳು.",
            harvestEn = "Harvest when fruits reach full size and ridges disappear.",
            harvestKn = "ಹಣ್ಣುಗಳು ಪೂರ್ಣ ಗಾತ್ರಕ್ಕೆ ಬಂದಾಗ ಮತ್ತು ಅಂಚುಗಳು ಕಣ್ಮರೆಯಾದಾಗ ಕೊಯ್ಲು ಮಾಡಿ.",
            marketEn = "Local wholesale fruit markets.",
            marketKn = "ಸ್ಥಳೀಯ ಸಗಟು ಹಣ್ಣಿನ ಮಾರುಕಟ್ಟೆಗಳು.",
            organicEn = "Use of bio-fertilizers and green mulching.",
            organicKn = "ಜೈವಿಕ ಗೊಬ್ಬರಗಳು ochu ಹಸಿರು ಹೊದಿಕೆಯ ಬಳಕೆ.",
            districtsEn = "Mandya, Chamrajanagar, Nanjangud, Belagavi.",
            districtsKn = "ಮಂಡ್ಯ, ಚಾಮರಾಜನಗರ, ನಂಜನಗೂಡು, ಬೆಳಗಾವಿ."
        ),
        CategoryEntity(
            nameEn = "Maize", nameKn = "ಮೆಕ್ಕೆಜೋಳ",
            descriptionEn = "Versatile crop used for food, fodder, and industrial products.",
            descriptionKn = "ಆಹಾರ, ಮೇವು ಮತ್ತು ಕೈಗಾರಿಕಾ ಉತ್ಪನ್ನಗಳಿಗೆ ಬಳಸುವ ಬಹುಮುಖ ಬೆಳೆ.",
            imageUrl = "https://images.unsplash.com/photo-1551731589-22240974ad61",
            soilEn = "Deep, fertile soils rich in organic matter.",
            soilKn = "ಸಾವಯವ ಅಂಶಗಳಿಂದ ಕೂಡಿದ ಆಳವಾದ, ಫಲವತ್ತಾದ ಮಣ್ಣು.",
            weatherEn = "Moderately warm climate with 21°C to 30°C.",
            weatherKn = "೨೧°C ನಿಂದ ೩೦°C ತಾಪಮಾನವಿರುವ ಸಾಧಾರಣ ಬೆಚ್ಚನೆಯ ಹವಾಮಾನ.",
            waterEn = "Critical stages: Silking and Tasseling.",
            waterKn = "ಪ್ರಮುಖ ಹಂತಗಳು: ತೆನೆ ಬರುವ ಮತ್ತು ಹೂ ಬಿಡುವ ಹಂತ.",
            fertilizerEn = "150:75:40 kg NPK per hectare.",
            fertilizerKn = "ಪ್ರತಿ ಹೆಕ್ಟೇರ್‌ಗೆ ೧೫೦:೭೫:೪೦ ಕೆಜಿ NPK.",
            pestEn = "Fall Armyworm is a major threat.",
            pestKn = "ಸೈನಿಕ ಹುಳು ಪ್ರಮುಖ ಬೆದರಿಕೆಯಾಗಿದೆ.",
            harvestEn = "Harvest when kernels turn hard and moisture is <20%.",
            harvestKn = "ಕಾಳುಗಳು ಗಟ್ಟಿಯಾದಾಗ ಮತ್ತು ತೇವಾಂಶ <೨೦% ಇದ್ದಾಗ ಕೊಯ್ಲು ಮಾಡಿ.",
            marketEn = "Direct sale to poultry feed industries.",
            marketKn = "ಕೋಳಿ ಮೇವು ಉದ್ಯಮಗಳಿಗೆ ನೇರ ಮಾರಾಟ.",
            organicEn = "Integration of livestock with farming.",
            organicKn = "ಕೃಷಿಯೊಂದಿಗೆ ಜಾನುವಾರುಗಳ ಏಕೀಕರಣ.",
            districtsEn = "Davanagere, Haveri, Belagavi, Bagalkot.",
            districtsKn = "ದಾವಣಗೆರೆ, ಹಾವೇರಿ, ಬೆಳಗಾವಿ, ಬಾಗಲಕೋಟೆ."
        ),
        CategoryEntity(
            nameEn = "Cotton", nameKn = "ಹತ್ತಿ",
            descriptionEn = "White gold, an important industrial crop for textile mills.",
            descriptionKn = "ಶ್ವೇತ ಚಿನ್ನ, ಜವಳಿ ಗಿರಣಿಗಳಿಗೆ ಪ್ರಮುಖ ಕೈಗಾರಿಕಾ ಬೆಳೆ.",
            imageUrl = "https://images.unsplash.com/photo-1594904351111-a072f80b1a71",
            soilEn = "Black cotton soil (Regur) is best for growth.",
            soilKn = "ಕಪ್ಪು ಹತ್ತಿ ಮಣ್ಣು (ರೆಗುರ್) ಬೆಳವಣಿಗೆಗೆ ಉತ್ತಮ.",
            weatherEn = "Warm and humid with at least 180 frost-free days.",
            weatherKn = "ಕನಿಷ್ಠ ೧೮೦ ದಿನಗಳ ಹಿಮರಹಿತ ಬೆಚ್ಚನೆಯ ಮತ್ತು ಆರ್ದ್ರ ಹವಾಮಾನ.",
            waterEn = "Regular water supply during flowering and boll formation.",
            waterKn = "ಹೂಬಿಡುವ ಮತ್ತು ಕಾಯಿ ಕಟ್ಟುವ ಹಂತದಲ್ಲಿ ನಿಯಮಿತ ನೀರು ಸರಬರಾಜು.",
            fertilizerEn = "120:60:60 kg NPK per hectare.",
            fertilizerKn = "ಪ್ರತಿ ಹೆಕ್ಟೇರ್‌ಗೆ ೧೨೦:೬೦:೬೦ ಕೆಜಿ NPK.",
            pestEn = "Bollworms and Jassids.",
            pestKn = "ಕಾಯಿ ಕೊರಕ ಮತ್ತು ನುಸಿಗಳು.",
            harvestEn = "Pick when bolls are fully opened and white fibers emerge.",
            harvestKn = "ಕಾಯಿಗಳು ಸಂಪೂರ್ಣವಾಗಿ ತೆರೆದು ಬಿಳಿ ನಾರುಗಳು ಹೊರಬಂದಾಗ ಆರಿಸಿ.",
            marketEn = "Ginning factories and CCI procurement.",
            marketKn = "ಜಿನಿಂಗ್ ಕಾರ್ಖಾನೆಗಳು ಮತ್ತು ಸಿಸಿಐ ಖರೀದಿ.",
            organicEn = "Use pheromone traps for pest control.",
            organicKn = "ಕೀಟ ನಿಯಂತ್ರಣಕ್ಕಾಗಿ ಫೆರೊಮೋನ್ ಬಲೆಗಳನ್ನು ಬಳಸಿ.",
            districtsEn = "Dharwad, Haveri, Bellary, Raichur.",
            districtsKn = "ಧಾರವಾಡ, ಹಾವೇರಿ, ಬಳ್ಳಾರಿ, ರಾಯಚೂರು."
        ),
        CategoryEntity(
            nameEn = "Chilli", nameKn = "ಮೆಣಸಿನಕಾಯಿ",
            descriptionEn = "Essential spice with high demand for both green and dry forms.",
            descriptionKn = "ಹಸಿರು ಮತ್ತು ಒಣ ರೂಪಗಳೆರಡಕ್ಕೂ ಹೆಚ್ಚಿನ ಬೇಡಿಕೆಯಿರುವ ಅತ್ಯಗತ್ಯ ಸಾಂಬಾರ ಪದಾರ್ಥ.",
            imageUrl = "https://images.unsplash.com/photo-1588252303782-cb80119abd6d",
            soilEn = "Well-drained loamy soils with pH 6.5-7.5.",
            soilKn = "೬.೫-೭.೫ pH ಇರುವ ಉತ್ತಮ ನೀರು ಬಸಿದುಹೋಗುವ ಮಣ್ಣು.",
            weatherEn = "Warm humid climate with 20°C to 30°C.",
            weatherKn = "೨೦°C ನಿಂದ ೩೦°C ತಾಪಮಾನವಿರುವ ಬೆಚ್ಚನೆಯ ಆರ್ದ್ರ ಹವಾಮಾನ.",
            waterEn = "Irrigate once in 7-10 days depending on soil.",
            waterKn = "ಮಣ್ಣಿನ ಆಧಾರದ ಮೇಲೆ ೭-೧೦ ದಿನಗಳಿಗೊಮ್ಮೆ ನೀರುಣಿಸಿ.",
            fertilizerEn = "150:75:75 kg NPK per hectare.",
            fertilizerKn = "ಪ್ರತಿ ಹೆಕ್ಟೇರ್‌ಗೆ ೧೫೦:೭೫:೭೫ ಕೆಜಿ NPK.",
            pestEn = "Thrips, Mites, and Fruit Rot.",
            pestKn = "ನುಸಿಗಳು, ನುಸಿಗಳು ochu ಹಣ್ಣು ಕೊಳೆತ ರೋಗ.",
            harvestEn = "Pick green chillies for vegetable, red for drying.",
            harvestKn = "ತರಕಾರಿಗಾಗಿ ಹಸಿರು ಮತ್ತು ಒಣಗಿಸಲು ಕೆಂಪು ಮೆಣಸಿನಕಾಯಿಗಳನ್ನು ಆರಿಸಿ.",
            marketEn = "Byadgi market is world-famous for dry chillies.",
            marketKn = "ಬ್ಯಾಡಗಿ ಮಾರುಕಟ್ಟೆಯು ಒಣ ಮೆಣಸಿನಕಾಯಿಗೆ ವಿಶ್ವಪ್ರಸಿದ್ಧವಾಗಿದೆ.",
            organicEn = "Use Dashaparni Kashaya for pest control.",
            organicKn = "ಕೀಟ ನಿಯಂತ್ರಣಕ್ಕಾಗಿ ದಶಪರ್ಣಿ ಕಷಾಯ ಬಳಸಿ.",
            districtsEn = "Haveri (Byadgi), Dharwad, Bellary.",
            districtsKn = "ಹಾವೇರಿ (ಬ್ಯಾಡಗಿ), ಧಾರವಾಡ, ಬಳ್ಳಾರಿ."
        ),
        CategoryEntity(
            nameEn = "Sugarcane", nameKn = "ಕಬ್ಬು",
            descriptionEn = "Major cash crop for sugar and ethanol production.",
            descriptionKn = "ಸಕ್ಕರೆ ಮತ್ತು ಎಥೆನಾಲ್ ಉತ್ಪಾದನೆಯ ಪ್ರಮುಖ ವಾಣಿಜ್ಯ ಬೆಳೆ.",
            imageUrl = "https://images.unsplash.com/photo-1593113617711-20a2cc563870",
            soilEn = "Heavy clay or loamy soils with good irrigation.",
            soilKn = "ಉತ್ತಮ ನೀರಾವರಿ ಸೌಲಭ್ಯವಿರುವ ಜೇಡಿಮಣ್ಣು ಅಥವಾ ಕೆಂಪು ಮಣ್ಣು.",
            weatherEn = "Tropical warm climate, 20°C to 35°C.",
            weatherKn = "೨೦°C ನಿಂದ ೩೫°C ತಾಪಮಾನವಿರುವ ಉಷ್ಣವಲಯದ ಹವಾಮಾನ.",
            waterEn = "Requires high water, 2000-2500 mm annually.",
            waterKn = "ಹೆಚ್ಚಿನ ನೀರಿನ ಅಗತ್ಯವಿದೆ, ವಾರ್ಷಿಕವಾಗಿ ೨೦೦೦-೨೫೦೦ ಮಿಮೀ.",
            fertilizerEn = "250:100:125 kg NPK per hectare.",
            fertilizerKn = "ಪ್ರತಿ ಹೆಕ್ಟೇರ್‌ಗೆ ೨೫೦:೧೦೦:೧೨೫ ಕೆಜಿ NPK.",
            pestEn = "Stem borer and Woolly aphid.",
            pestKn = "ಕಾಂಡ ಕೊರಕ ಮತ್ತು ಉಣ್ಣೆ ನುಸಿ.",
            harvestEn = "Harvest when sugar content (Brix) is maximum.",
            harvestKn = "ಸಕ್ಕರೆ ಅಂಶ (ಬ್ರಿಕ್ಸ್) ಗರಿಷ್ಠ ಮಟ್ಟದಲ್ಲಿದ್ದಾಗ ಕೊಯ್ಲು ಮಾಡಿ.",
            marketEn = "Direct supply to sugar factories.",
            marketKn = "ಸಕ್ಕರೆ ಕಾರ್ಖಾನೆಗಳಿಗೆ ನೇರ ಪೂರೈಕೆ.",
            organicEn = "Recycling of trash and bio-gas slurry.",
            organicKn = "ಕಬ್ಬಿನ ಕಸ ಮತ್ತು ಬಯೋ-ಗ್ಯಾಸ್ ಸ್ಲರಿಯ ಮರುಬಳಕೆ.",
            districtsEn = "Belagavi, Mandya, Bagalkot, Bijapur.",
            districtsKn = "ಬೆಳಗಾವಿ, ಮಂಡ್ಯ, ಬಾಗಲಕೋಟೆ, ಬಿಜಾಪುರ."
        ),
        CategoryEntity(
            nameEn = "Mango", nameKn = "ಮಾವು",
            descriptionEn = "King of fruits, major horticultural crop of Karnataka.",
            descriptionKn = "ಹಣ್ಣುಗಳ ರಾಜ, ಕರ್ನಾಟಕದ ಪ್ರಮುಖ ತೋಟಗಾರಿಕಾ ಬೆಳೆ.",
            imageUrl = "https://images.unsplash.com/photo-1553134831-99efd173375a",
            soilEn = "Well-drained loamy soils, adaptable to many types.",
            soilKn = "ಉತ್ತಮ ನೀರು ಬಸಿದುಹೋಗುವ ಕೆಂಪು ಮಣ್ಣು.",
            weatherEn = "Warm climate with distinct dry season for flowering.",
            weatherKn = "ಹೂಬಿಡಲು ಪ್ರತ್ಯೇಕ ಒಣ ಋತುವನ್ನು ಹೊಂದಿರುವ ಬೆಚ್ಚನೆಯ ಹವಾಮಾನ.",
            waterEn = "Irrigate young plants regularly; older ones during fruit set.",
            waterKn = "ಎಳೆಯ ಗಿಡಗಳಿಗೆ ನಿಯಮಿತವಾಗಿ ನೀರುಣಿಸಿ; ಹಳೆಯವುಗಳಿಗೆ ಕಾಯಿ ಕಟ್ಟುವಾಗ ನೀರುಣಿಸಿ.",
            fertilizerEn = "1kg N, 0.5kg P, and 1kg K per tree annually.",
            fertilizerKn = "ಪ್ರತಿ ಮರಕ್ಕೆ ವಾರ್ಷಿಕ ೧ ಕೆಜಿ ಸಾರಜನಕ, ೦.೫ ಕೆಜಿ ರಂಜಕ ಮತ್ತು ೧ ಕೆಜಿ ಪೊಟ್ಯಾಶ್.",
            pestEn = "Hopper and Fruit fly.",
            pestKn = "ಜಿಗಿ ಹುಳು ಮತ್ತು ಹಣ್ಣಿನ ನೊಣ.",
            harvestEn = "Harvest when fruit skin turns slightly light green/yellow.",
            harvestKn = "ಹಣ್ಣಿನ ಸಿಪ್ಪೆ ಸ್ವಲ್ಪ ತಿಳಿ ಹಸಿರು/ಹಳದಿ ಬಣ್ಣಕ್ಕೆ ತಿರುಗಿದಾಗ ಕೊಯ್ಲು ಮಾಡಿ.",
            marketEn = "Hopcoms and specialized mango markets.",
            marketKn = "ಹಾಪ್‌ಕಾಮ್ಸ್ ಮತ್ತು ವಿಶೇಷ ಮಾವಿನ ಮಾರುಕಟ್ಟೆಗಳು.",
            organicEn = "Apply Panchagavya and Amrit Pani.",
            organicKn = "ಪಂಚಗವ್ಯ ಮತ್ತು ಅಮೃತ ಪಾಣಿಯನ್ನು ಅನ್ವಯಿಸಿ.",
            districtsEn = "Kolar, Ramanagara, Chikkaballapur.",
            districtsKn = "ಕೋಲಾರ, ರಾಮನಗರ, ಚಿಕ್ಕಬಳ್ಳಾಪುರ."
        ),
        CategoryEntity(
            nameEn = "Groundnut", nameKn = "ಕಡಲೆಕಾಯಿ",
            descriptionEn = "Important oilseed crop with high protein content.",
            descriptionKn = "ಹೆಚ್ಚಿನ ಪ್ರೊಟೀನ್ ಅಂಶವಿರುವ ಪ್ರಮುಖ ಎಣ್ಣೆಕಾಳು ಬೆಳೆ.",
            imageUrl = "https://images.unsplash.com/photo-1528448842417-64906f23f66d",
            soilEn = "Light sandy loams for easy pegging and harvesting.",
            soilKn = "ಸುಲಭವಾಗಿ ಕಾಯಿ ಬಿಡಲು ಮತ್ತು ಕೊಯ್ಲು ಮಾಡಲು ಹಗುರವಾದ ಮರಳು ಮಿಶ್ರಿತ ಕೆಂಪು ಮಣ್ಣು.",
            weatherEn = "Warm climate with well-distributed rainfall.",
            weatherKn = "ಉತ್ತಮ ಮಳೆಯ ಹಂಚಿಕೆಯಿರುವ ಬೆಚ್ಚನೆಯ ಹವಾಮಾನ.",
            waterEn = "Critical stages: Flowering and Pegging.",
            waterKn = "ಪ್ರಮುಖ ಹಂತಗಳು: ಹೂಬಿಡುವ ochu ಕಾಯಿ ಕಟ್ಟುವ ಹಂತ.",
            fertilizerEn = "25:50:25 kg NPK per hectare plus Gypsum.",
            fertilizerKn = "ಪ್ರತಿ ಹೆಕ್ಟೇರ್‌ಗೆ ೨೫:೫೦:೨೫ ಕೆಜಿ NPK ಮತ್ತು ಜಿಪ್ಸಮ್.",
            pestEn = "Leaf miner and Aphids.",
            pestKn = "ಎಲೆ ಕೊರೆಯುವ ಹುಳು ಮತ್ತು ಜೇನು ನೊಣಗಳು.",
            harvestEn = "Harvest when pods turn brown and inside shell is dark.",
            harvestKn = "ಕಾಯಿಗಳು ಕಂದು ಬಣ್ಣಕ್ಕೆ ತಿರುಗಿದಾಗ ಮತ್ತು ಸಿಪ್ಪೆಯ ಒಳಭಾಗ ಕಪ್ಪಾದಾಗ ಕೊಯ್ಲು ಮಾಡಿ.",
            marketEn = "APMC oilseed markets.",
            marketKn = "ಎಪಿಎಂಸಿ ಎಣ್ಣೆಕಾಳು ಮಾರುಕಟ್ಟೆಗಳು.",
            organicEn = "Seed treatment with Trichoderma.",
            organicKn = "ಟ್ರೈಕೋಡರ್ಮಾ ಮೂಲಕ ಬೀಜೋಪಚಾರ.",
            districtsEn = "Tumkur, Chitradurga, Davanagere.",
            districtsKn = "ತುಮಕೂರು, ಚಿತ್ರದುರ್ಗ, ದಾವಣಗೆರೆ."
        ),
        CategoryEntity(
            nameEn = "Coffee", nameKn = "ಕಾಫಿ",
            descriptionEn = "Major beverage crop in hilly terrains of Malnad.",
            descriptionKn = "ಮಲೆನಾಡಿನ ಗುಡ್ಡಗಾಡು ಪ್ರದೇಶಗಳ ಪ್ರಮುಖ ಪಾನೀಯ ಬೆಳೆ.",
            imageUrl = "https://images.unsplash.com/photo-1559056199-641a0ac8b55e",
            soilEn = "Deep, friable, acidic loamy soil (pH 5.0-6.0).",
            soilKn = "ಆಳವಾದ, ಆಮ್ಲೀಯ ಕೆಂಪು ಮಣ್ಣು (pH ೫.೦-೬.೦).",
            weatherEn = "Cool, humid climate with 15°C to 25°C.",
            weatherKn = "೧೫°C ನಿಂದ ೨೫°C ತಾಪಮಾನವಿರುವ ತಂಪಾದ, ಆರ್ದ್ರ ಹವಾಮಾನ.",
            waterEn = "Sprinkler irrigation to induce blossoming.",
            waterKn = "ಹೂವು ಅರಳಿಸಲು ಸ್ಪ್ರಿಂಕ್ಲರ್ ನೀರಾವರಿ.",
            fertilizerEn = "Balanced application of NPK and micro-nutrients.",
            fertilizerKn = "NPK ಮತ್ತು ಲಘು ಪೋಷಕಾಂಶಗಳ ಸಮತೋಲಿತ ಅನ್ವಯ.",
            pestEn = "Coffee berry borer and White stem borer.",
            pestKn = "ಕಾಫಿ ಹಣ್ಣು ಕೊರಕ ಮತ್ತು ಬಿಳಿ ಕಾಂಡ ಕೊರಕ.",
            harvestEn = "Selectively pick ripe red berries.",
            harvestKn = "ಹಣ್ಣಾದ ಕೆಂಪು ಕಾಫಿ ಹಣ್ಣುಗಳನ್ನು ಆರಿಸಿ.",
            marketEn = "Coffee Board and private exporters.",
            marketKn = "ಕಾಫಿ ಮಂಡಳಿ ಮತ್ತು ಖಾಸಗಿ ರಫ್ತುದಾರರು.",
            organicEn = "Shade management and compost application.",
            organicKn = "ನೆರಳು ನಿರ್ವಹಣೆ ಮತ್ತು ಕಾಂಪೋಸ್ಟ್ ಅನ್ವಯ.",
            districtsEn = "Kodagu, Chikmagalur, Hassan.",
            districtsKn = "ಕೊಡಗು, ಚಿಕ್ಕಮಗಳೂರು, ಹಾಸನ."
        ),
        CategoryEntity(
            nameEn = "Pepper", nameKn = "ಮೆಣಸು",
            descriptionEn = "Black gold of the spice world, grown as an intercrop.",
            descriptionKn = "ಸಾಂಬಾರ ಲೋಕದ ಕಪ್ಪು ಚಿನ್ನ, ಅಂತರಬೆಳೆಯಾಗಿ ಬೆಳೆಯಲಾಗುತ್ತದೆ.",
            imageUrl = "https://images.unsplash.com/photo-1543884842-88775432657e",
            soilEn = "Well-drained red loamy soils rich in humus.",
            soilKn = "ಸಾವಯವ ಅಂಶಗಳಿಂದ ಕೂಡಿದ ಉತ್ತಮ ನೀರು ಬಸಿದುಹೋಗುವ ಕೆಂಪು ಮಣ್ಣು.",
            weatherEn = "Warm and humid climate with 20°C to 30°C.",
            weatherKn = "೨೦°C ನಿಂದ ೩೦°C ತಾಪಮಾನವಿರುವ ಬೆಚ್ಚನೆಯ ಮತ್ತು ಆರ್ದ್ರ ಹವಾಮಾನ.",
            waterEn = "Regular watering during dry months is essential.",
            waterKn = "ಒಣ ತಿಂಗಳುಗಳಲ್ಲಿ ನಿಯಮಿತ ನೀರುಣಿಸುವಿಕೆ ಅಗತ್ಯ.",
            fertilizerEn = "100g N, 40g P, and 140g K per vine annually.",
            fertilizerKn = "ಪ್ರತಿ ಬಳ್ಳಿಗೆ ವಾರ್ಷಿಕ ೧೦೦ ಗ್ರಾಂ ಸಾರಜನಕ, ೪೦ ಗ್ರಾಂ ರಂಜಕ ಮತ್ತು ೧೪೦ ಗ್ರಾಂ ಪೊಟ್ಯಾಶ್.",
            pestEn = "Pollu beetle and Root rot disease.",
            pestKn = "ಪೊಳ್ಳು ಜೀರುಂಡೆ ಮತ್ತು ಬೇರು ಕೊಳೆತ ರೋಗ.",
            harvestEn = "Harvest when one or two berries turn red on the spike.",
            harvestKn = "ಗೊಂಚಲಿನಲ್ಲಿ ಒಂದು ಅಥವಾ ಎರಡು ಹಣ್ಣುಗಳು ಕೆಂಪಾದಾಗ ಕೊಯ್ಲು ಮಾಡಿ.",
            marketEn = "Local spice markets and exports.",
            marketKn = "ಸ್ಥಳೀಯ ಸಾಂಬಾರ ಮಾರುಕಟ್ಟೆಗಳು ಮತ್ತು ರಫ್ತು.",
            organicEn = "Use of Glomus fasiculatum for root health.",
            organicKn = "ಬೇರಿನ ಆರೋಗ್ಯಕ್ಕಾಗಿ ಗ್ಲೋಮಸ್ ಫ್ಯಾಸಿಕ್ಯುಲಾಟಮ್ ಬಳಕೆ.",
            districtsEn = "Kodagu, Uttara Kannada, Chikmagalur.",
            districtsKn = "ಕೊಡಗು, ಉತ್ತರ ಕನ್ನಡ, ಚಿಕ್ಕಮಗಳೂರು."
        )
    )

    val tips = mutableListOf<FarmingTipEntity>().apply {
        // Paddy Tips
        add(FarmingTipEntity(
            titleEn = "SRI Method Planting", titleKn = "ಶ್ರೀ ಪದ್ಧತಿ ನಾಟಿ",
            descriptionEn = "Use 10-12 day old seedlings for transplanting.",
            descriptionKn = "ನಾಟಿ ಮಾಡಲು ೧೦-೧೨ ದಿನಗಳ ಎಳೆಯ ಸಸಿಗಳನ್ನು ಬಳಸಿ.",
            categoryEn = "Paddy", categoryKn = "ಭತ್ತ",
            pestLevelEn = "Low", pestLevelKn = "ಕಡಿಮೆ",
            recommendationEn = "Mandya, Raichur", recommendationKn = "ಮಂಡ್ಯ, ರಾಯಚೂರು",
            imageUrl = "https://images.unsplash.com/photo-1536627217140-781566911684",
            fullAdviceEn = "The System of Rice Intensification (SRI) involves younger seedlings and wider spacing.",
            fullAdviceKn = "ಶ್ರೀ ಪದ್ಧತಿಯಲ್ಲಿ ಎಳೆಯ ಸಸಿಗಳನ್ನು ಮತ್ತು ಹೆಚ್ಚಿನ ಅಂತರವನ್ನು ಬಳಸಲಾಗುತ್ತದೆ.",
            waterScheduleEn = "Maintain thin film of water, avoid flooding.",
            waterScheduleKn = "ತೆಳುವಾದ ನೀರಿನ ಪದರವನ್ನು ಕಾಯ್ದುಕೊಳ್ಳಿ, ಅತಿಯಾದ ನೀರನ್ನು ತಪ್ಪಿಸಿ.",
            fertilizerScheduleEn = "Apply FYM 10 tons/ha before transplanting.",
            fertilizerScheduleKn = "ನಾಟಿ ಮಾಡುವ ಮೊದಲು ೧೦ ಟನ್/ಹೆಕ್ಟೇರ್ ಕೊಟ್ಟಿಗೆ ಗೊಬ್ಬರ ಅನ್ವಯಿಸಿ.",
            preventionEn = "Keep field clean of weeds and alternate drying.",
            preventionKn = "ಹೊಲವನ್ನು ಕಳೆರಹಿತವಾಗಿಡಿ ಮತ್ತು ನೀರು ಬತ್ತುವಂತೆ ಮಾಡಿ.",
            timingEn = "Early Kharif (June-July).",
            timingKn = "ಮುಂಗಾರು ಹಂಗಾಮಿನ ಪ್ರಾರಂಭ (ಜೂನ್-ಜುಲೈ).",
            expertSuggestionsEn = "Use conoweeder for aeration.",
            expertSuggestionsKn = "ಗಾಳಿ ಸಂಚಾರಕ್ಕಾಗಿ ಕೋನೋವೀಡರ್ ಬಳಸಿ."
        ))
        add(FarmingTipEntity(
            titleEn = "Blast Disease Alert", titleKn = "ಬೆಂಕಿ ರೋಗದ ಎಚ್ಚರಿಕೆ",
            descriptionEn = "Circular brown spots with grey centers on leaves.",
            descriptionKn = "ಎಲೆಗಳ ಮೇಲೆ ಬೂದು ಮಧ್ಯಭಾಗವಿರುವ ಕಂದು ಬಣ್ಣದ ಚುಕ್ಕೆಗಳು.",
            categoryEn = "Paddy", categoryKn = "ಭತ್ತ",
            pestLevelEn = "High", pestLevelKn = "ಹೆಚ್ಚು",
            recommendationEn = "Shimoga, Davanagere", recommendationKn = "ಶಿವಮೊಗ್ಗ, ದಾವಣಗೆರೆ",
            imageUrl = "https://images.unsplash.com/photo-1536627217140-781566911684",
            fullAdviceEn = "Blast disease can devastate yield if not treated early with fungicides.",
            fullAdviceKn = "ಬೆಂಕಿ ರೋಗವನ್ನು ಆರಂಭದಲ್ಲೇ ಹತೋಟಿ ಮಾಡದಿದ್ದರೆ ಇಳುವರಿ ಕುಂಠಿತವಾಗುತ್ತದೆ.",
            preventionEn = "Use resistant varieties and avoid excess Nitrogen.",
            preventionKn = "ರೋಗ ನಿರೋಧಕ ತಳಿಗಳನ್ನು ಬಳಸಿ ಮತ್ತು ಅತಿಯಾದ ಸಾರಜನಕ ತಪ್ಪಿಸಿ."
        ))

        // Areca Nut Tips
        add(FarmingTipEntity(
            titleEn = "Fruit Rot Management", titleKn = "ಕೊಳೆ ರೋಗ ನಿರ್ವಹಣೆ",
            descriptionEn = "Spray 1% Bordeaux mixture before monsoon.",
            descriptionKn = "ಮಳೆಗಾಲದ ಮೊದಲು ೧% ಬೋರ್ಡೋ ಮಿಶ್ರಣವನ್ನು ಸಿಂಪಡಿಸಿ.",
            categoryEn = "Areca Nut", categoryKn = "ಅಡಿಕೆ",
            pestLevelEn = "Critical", pestLevelKn = "ಕ್ಲಿಷ್ಟಕರ",
            recommendationEn = "Sirsi, Sagar", recommendationKn = "ಶಿರಸಿ, ಸಾಗರ",
            imageUrl = "https://images.unsplash.com/photo-1597916829826-02e5bb4a54e0",
            fullAdviceEn = "Fruit rot or 'Kole Roga' is the most serious disease in Malnad regions.",
            fullAdviceKn = "ಮಲೆನಾಡು ಪ್ರದೇಶಗಳಲ್ಲಿ ಕೊಳೆ ರೋಗವು ಅತ್ಯಂತ ಗಂಭೀರವಾದ ಕಾಯಿಲೆಯಾಗಿದೆ.",
            waterScheduleEn = "Ensure good drainage to prevent waterlogging.",
            waterScheduleKn = "ನೀರು ನಿಲ್ಲದಂತೆ ಉತ್ತಮ ಬಸಿಕಾಲುವೆ ವ್ಯವಸ್ಥೆ ಮಾಡಿ.",
            preventionEn = "Clear dry leaves and infected nuts from the base.",
            preventionKn = "ಮರದ ಬುಡದಿಂದ ಒಣ ಎಲೆ ಮತ್ತು ರೋಗಗ್ರಸ್ತ ಅಡಿಕೆಗಳನ್ನು ತೆಗೆಯಿರಿ."
        ))

        // Coconut Tips
        add(FarmingTipEntity(
            titleEn = "Coconut Basin Management", titleKn = "ತೆಂಗಿನ ಮಡಿ ನಿರ್ವಹಣೆ",
            descriptionEn = "Maintain 1.8m radius basin for adult palms.",
            descriptionKn = "ಬೆಳೆದ ತೆಂಗಿನ ಮರಗಳಿಗೆ ೧.೮ ಮೀ ವ್ಯಾಸದ ಮಡಿ ನಿರ್ವಹಿಸಿ.",
            categoryEn = "Coconut", categoryKn = "ತೆಂಗು",
            pestLevelEn = "Low", pestLevelKn = "ಕಡಿಮೆ",
            recommendationEn = "Tumkur, Hassan", recommendationKn = "ತುಮಕೂರು, ಹಾಸನ",
            imageUrl = "https://images.unsplash.com/photo-1589923188900-85dae523342b"
        ))

        // Tomato Tips
        add(FarmingTipEntity(
            titleEn = "Tomato Damping Off Control", titleKn = "ಟೊಮಾಟೊ ಸಸಿ ಮಡಿ ಕೊಳೆತ ನಿಯಂತ್ರಣ",
            descriptionEn = "Treat seeds with Trichoderma before sowing.",
            descriptionKn = "ಬಿತ್ತುವ ಮೊದಲು ಬೀಜಗಳನ್ನು ಟ್ರೈಕೋಡರ್ಮಾದಿಂದ ಸಂಸ್ಕರಿಸಿ.",
            categoryEn = "Tomato", categoryKn = "ಟೊಮಾಟೊ",
            pestLevelEn = "Medium", pestLevelKn = "ಮಧ್ಯಮ",
            recommendationEn = "Kolar, Chikkaballapur", recommendationKn = "ಕೋಲಾರ, ಚಿಕ್ಕಬಳ್ಳಾಪುರ",
            imageUrl = "https://images.unsplash.com/photo-1592841200221-a6898f307bac"
        ))

        // Onion Tips
        add(FarmingTipEntity(
            titleEn = "Onion Thrips Management", titleKn = "ಈರುಳ್ಳಿ ನುಸಿ ನಿರ್ವಹಣೆ",
            descriptionEn = "Spray Dimethoate (2ml/L) if thrips population exceeds 15/plant.",
            descriptionKn = "ಪ್ರತಿ ಗಿಡಕ್ಕೆ ೧೫ಕ್ಕಿಂತ ಹೆಚ್ಚು ನುಸಿಗಳಿದ್ದರೆ ಡೈಮೆಥೋಯೇಟ್ ಸಿಂಪಡಿಸಿ.",
            categoryEn = "Onion", categoryKn = "ಈರುಳ್ಳಿ",
            pestLevelEn = "Moderate", pestLevelKn = "ಸಾಧಾರಣ",
            recommendationEn = "Chitradurga, Bagalkot", recommendationKn = "ಚಿತ್ರದುರ್ಗ, ಬಾಗಲಕೋಟೆ",
            imageUrl = "https://images.unsplash.com/photo-1508747703725-719777637510"
        ))

        // Banana Tips
        add(FarmingTipEntity(
            titleEn = "Banana Bunchy Top Virus", titleKn = "ಬಾಳೆ ಗೊಂಚಲು ಸುಳಿ ರೋಗ",
            descriptionEn = "Eradicate affected plants to prevent spread.",
            descriptionKn = "ರೋಗ ಹರಡುವುದನ್ನು ತಡೆಯಲು ಪೀಡಿತ ಗಿಡಗಳನ್ನು ನಾಶಪಡಿಸಿ.",
            categoryEn = "Banana", categoryKn = "ಬಾಳೆ",
            pestLevelEn = "High", pestLevelKn = "ಹೆಚ್ಚು",
            recommendationEn = "Mandya, Chamrajanagar", recommendationKn = "ಮಂಡ್ಯ, ಚಾಮರಾಜನಗರ",
            imageUrl = "https://images.unsplash.com/photo-1528825871115-3581a5387919"
        ))

        // Maize Tips
        add(FarmingTipEntity(
            titleEn = "Fall Armyworm Alert", titleKn = "ಸೈನಿಕ ಹುಳು ಎಚ್ಚರಿಕೆ",
            descriptionEn = "Monitor whorls for pinhole damage and excreta.",
            descriptionKn = "ಸಸಿಗಳ ಸುಳಿಯಲ್ಲಿ ರಂಧ್ರಗಳು ಮತ್ತು ಮಲವಿದೆಯೇ ಎಂದು ಗಮನಿಸಿ.",
            categoryEn = "Maize", categoryKn = "ಮೆಕ್ಕೆಜೋಳ",
            pestLevelEn = "Critical", pestLevelKn = "ಕ್ಲಿಷ್ಟಕರ",
            recommendationEn = "Davanagere, Haveri", recommendationKn = "ದಾವಣಗೆರೆ, ಹಾವೇರಿ",
            imageUrl = "https://images.unsplash.com/photo-1551731589-22240974ad61"
        ))

        // Cotton Tips
        add(FarmingTipEntity(
            titleEn = "Cotton Bollworm Control", titleKn = "ಹತ್ತಿ ಕಾಯಿ ಕೊರಕ ನಿಯಂತ್ರಣ",
            descriptionEn = "Install pheromone traps (5/acre) for monitoring.",
            descriptionKn = "ನಿರ್ವಹಣೆಗಾಗಿ ಎಕರೆಗೆ ೫ ಫೆರೊಮೋನ್ ಬಲೆಗಳನ್ನು ಅಳವಡಿಸಿ.",
            categoryEn = "Cotton", categoryKn = "ಹತ್ತಿ",
            pestLevelEn = "High", pestLevelKn = "ಹೆಚ್ಚು",
            recommendationEn = "Dharwad, Raichur", recommendationKn = "ಧಾರವಾಡ, ರಾಯಚೂರು",
            imageUrl = "https://images.unsplash.com/photo-1594904351111-a072f80b1a71"
        ))

        // Chilli Tips
        add(FarmingTipEntity(
            titleEn = "Chilli Leaf Curl Control", titleKn = "ಮೆಣಸಿನಕಾಯಿ ಮುದುರು ರೋಗ ನಿಯಂತ್ರಣ",
            descriptionEn = "Control whitefly vectors using yellow sticky traps.",
            descriptionKn = "ಹಳದಿ ಅಂಟು ಬಲೆಗಳನ್ನು ಬಳಸಿ ಬಿಳಿ ನೊಣಗಳನ್ನು ಹತೋಟಿ ಮಾಡಿ.",
            categoryEn = "Chilli", categoryKn = "ಮೆಣಸಿನಕಾಯಿ",
            pestLevelEn = "Medium", pestLevelKn = "ಮಧ್ಯಮ",
            recommendationEn = "Haveri, Bellary", recommendationKn = "ಹಾವೇರಿ, ಬಳ್ಳಾರಿ",
            imageUrl = "https://images.unsplash.com/photo-1588252303782-cb80119abd6d"
        ))

        // Sugarcane Tips
        add(FarmingTipEntity(
            titleEn = "Sugarcane Early Shoot Borer", titleKn = "ಕಬ್ಬಿನ ಸುಳಿ ಕೊರಕ",
            descriptionEn = "Adopt trash mulching to reduce borer incidence.",
            descriptionKn = "ಕೊರಕಗಳ ಹಾವಳಿ ತಡೆಯಲು ಕಬ್ಬಿನ ಕಸದಿಂದ ಮಣ್ಣನ್ನು ಮುಚ್ಚಿ.",
            categoryEn = "Sugarcane", categoryKn = "ಕಬ್ಬು",
            pestLevelEn = "Moderate", pestLevelKn = "ಸಾಧಾರಣ",
            recommendationEn = "Belagavi, Mandya", recommendationKn = "ಬೆಳಗಾವಿ, ಮಂಡ್ಯ",
            imageUrl = "https://images.unsplash.com/photo-1593113617711-20a2cc563870"
        ))
        
        // Populate more tips for each category (5 tips per category as required)
        val allCategoryNames = listOf("Paddy", "Areca Nut", "Coconut", "Tomato", "Onion", "Banana", "Maize", "Cotton", "Chilli", "Sugarcane", "Mango", "Groundnut", "Coffee", "Pepper")
        val categoryMapKn = mapOf(
            "Paddy" to "ಭತ್ತ", "Areca Nut" to "ಅಡಿಕೆ", "Coconut" to "ತೆಂಗು", "Tomato" to "ಟೊಮಾಟೊ", 
            "Onion" to "ಈರುಳ್ಳಿ", "Banana" to "ಬಾಳೆ", "Maize" to "ಮೆಕ್ಕೆಜೋಳ", "Cotton" to "ಹತ್ತಿ", 
            "Chilli" to "ಮೆಣಸಿನಕಾಯಿ", "Sugarcane" to "ಕಬ್ಬು", "Mango" to "ಮಾವು", "Groundnut" to "ಕಡಲೆಕಾಯಿ", 
            "Coffee" to "ಕಾಫಿ", "Pepper" to "ಮೆಣಸು"
        )

        allCategoryNames.forEach { catEn ->
            val catKn = categoryMapKn[catEn] ?: catEn
            val existingCount = filter { it.categoryEn == catEn }.size
            repeat(5 - existingCount) { i ->
                add(FarmingTipEntity(
                    titleEn = "$catEn Management Tip ${i + existingCount + 1}",
                    titleKn = "$catKn ನಿರ್ವಹಣೆ ಸಲಹೆ ${i + existingCount + 1}",
                    descriptionEn = "Essential advisory for $catEn cultivation and protection.",
                    descriptionKn = "$catKn ಕೃಷಿ ಮತ್ತು ರಕ್ಷಣೆಗೆ ಅಗತ್ಯವಾದ ಸಲಹೆ.",
                    categoryEn = catEn,
                    categoryKn = catKn,
                    pestLevelEn = "Medium",
                    pestLevelKn = "ಮಧ್ಯಮ",
                    recommendationEn = "Karnataka State",
                    recommendationKn = "ಕರ್ನಾಟಕ ರಾಜ್ಯ",
                    imageUrl = categories.find { it.nameEn == catEn }?.imageUrl ?: "https://images.unsplash.com/photo-1523348837708-15d4a09cfac2",
                    fullAdviceEn = "Comprehensive guide for $catEn farmers to improve yield and quality.",
                    fullAdviceKn = "$catKn ಬೆಳೆಗಾರರಿಗೆ ಇಳುವರಿ ಮತ್ತು ಗುಣಮಟ್ಟ ಹೆಚ್ಚಿಸಲು ಸಮಗ್ರ ಮಾರ್ಗದರ್ಶಿ."
                ))
            }
        }
    }

    val stories = listOf(
        StoryEntity(
            farmerName = "Manjunath Gowda", village = "Hosahalli",
            storyEn = "Manjunath doubled his paddy yield using SRI technique and organic fertilizers.",
            storyKn = "ಮಂಜುನಾಥ್ ಗೌಡರು ಶ್ರೀ ಪದ್ಧತಿ ochu ಸಾವಯವ ಗೊಬ್ಬರ ಬಳಸಿ ಭತ್ತದ ಇಳುವರಿಯನ್ನು ದುಪ್ಪಟ್ಟುಗೊಳಿಸಿದರು.",
            beforeResult = "15 Quintals", afterResult = "30 Quintals",
            imageUrl = "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d"
        ),
        StoryEntity(
            farmerName = "Shantavva", village = "Byadgi",
            storyEn = "Switched to drip irrigation for Chilli and saved 40% water while increasing quality.",
            storyKn = "ಶಾಂತವ್ವ ಅವರು ಮೆಣಸಿನಕಾಯಿಗೆ ಹನಿ ನೀರಾವರಿ ಅಳವಡಿಸಿ ಶೇ.೪೦ ರಷ್ಟು ನೀರನ್ನು ಉಳಿಸಿ ಗುಣಮಟ್ಟ ಹೆಚ್ಚಿಸಿದರು.",
            beforeResult = "Avg Quality", afterResult = "Export Quality",
            imageUrl = "https://images.unsplash.com/photo-1567532939604-b6b5b0ad2604"
        )
    )
}
