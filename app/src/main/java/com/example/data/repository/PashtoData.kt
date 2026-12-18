package com.example.data.repository

import com.example.model.*

object PashtoData {

    val famousPashtuns = listOf(
        Person(
            id = "khushal_khan",
            nameEn = "Khushal Khan Khattak",
            namePs = "خوشحال خان خټک",
            nameUr = "خوشحال خان خٹک",
            era = "1613 – 1689 CE",
            titlePs = "د تورې او قلم خاوند (Master of Sword and Pen)",
            biography = "Khushal Khan Khattak was a legendary warrior-poet, tribal chieftain of the Khattak tribe, and a pivotal figure who unified Pashto literary traditions with national consciousness. He wrote prolifically on philosophy, statecraft, warfare, hunting, and ethics.",
            timeline = listOf(
                "1613: Born in Akora Khattak near Peshawar",
                "1640: Appointed chief of the Khattak tribe and guardian of the royal Mughal highway",
                "1664: Imprisoned at Ranthambore Fort by Mughal Emperor Aurangzeb",
                "1668: Released, returned to Pashtun lands and raised the banner of resistance",
                "1689: Passed away in the hills of Doda in the Cherat range"
            ),
            achievements = listOf(
                "Authored more than 40,000 couplets across numerous masterworks",
                "Unified multiple Pashtun confederations under common political resistance",
                "Introduced the versatile Rubaiyat, Ghazal, and philosophical mathnawi into Pashto literature",
                "Established standards of classical Pashto poetic meter and martial rhetoric"
            ),
            importantWorks = listOf(
                "Kulliyat-e-Khushal (Complete Poetry Collection)",
                "Dastur al-Amal (Governance & Ethics)",
                "Fazal-Nama (Religious Philosophy)",
                "Tib-Nama (Medicine and Healing)",
                "Baz-Nama (Treatise on Falconry)"
            ),
            associatedPlaces = listOf("Akora Khattak", "Peshawar", "Nowshera", "Khyber Pass", "Attock"),
            historicalImportance = "Regarded as the National Poet of the Pashtuns and the foremost pioneer of classical Pashto martial and intellectual Renaissance.",
            quotesOrVerses = listOf(
                "د دستار سړی به ډېر په جهان ومومې\nد دستار او د پګړۍ ننګ سړی کم دی",
                "د افغان په ننګ مې وتړله توره\nننګیالی د زمانې خوشحال خټک یم"
            )
        ),
        Person(
            id = "rahman_baba",
            nameEn = "Rahman Baba (Abdur Rahman Mohmand)",
            namePs = "عبدالرحمان بابا",
            nameUr = "رحمان بابا",
            era = "1653 – 1711 CE",
            titlePs = "د پښتو د عاطفې او تصوف بلبل (Sufi Mystic of Pashto)",
            biography = "Abdur Rahman, revered as Rahman Baba, is the supreme Sufi poet of the Pashto language. His poetry emphasizes divine love, human equality, humility, peace, and spiritual asceticism, transcending tribal boundaries.",
            timeline = listOf(
                "1653: Born in Bahadur Kalay, a village near Peshawar",
                "1670-1685: Studied Islamic theology, Persian literature, and Sufism",
                "1690: Settled in Hazar Khwani where pilgrims and seekers gathered",
                "1711: Departed this world; his shrine in Hazar Khwani remains a major sanctuary"
            ),
            achievements = listOf(
                "Compiled the immortal Diwan of Rahman Baba, the most recited book of poetry among Pashtuns",
                "Created a universal humanistic philosophy emphasizing tolerance, love, and poverty over material greed",
                "His shrine serves as an annual cultural gathering of poets, musicians, and thinkers"
            ),
            importantWorks = listOf(
                "Diwan-e-Rahman Baba (Anthology of Mystical Ghazals)"
            ),
            associatedPlaces = listOf("Bahadur Kalay", "Hazar Khwani", "Peshawar Valley"),
            historicalImportance = "Revered across all Pashtun communities as the spiritual conscience and Nightingale of Pashto literature.",
            quotesOrVerses = listOf(
                "زه رحمان د عشق له کوره راوتلی یم\nچې په مینه مینه ګورم هر جهان ته",
                "کر د ګلو کړه چې سیمه دې ګلزار شي\nازغي مه کره په پښو کې به دې خوار شي"
            )
        ),
        Person(
            id = "ahmad_shah_durrani",
            nameEn = "Ahmad Shah Durrani (Ahmad Shah Baba)",
            namePs = "احمد شاه درانی (بابا)",
            nameUr = "احمد شاہ ابدالی",
            era = "1722 – 1772 CE",
            titlePs = "د عصري افغانستان بنسټ اېښودونکی (Father of Modern Afghanistan)",
            biography = "Ahmad Shah Abdali Durrani founded the Durrani Empire in 1747, uniting the diverse Afghan and Pashtun tribes into a sovereign modern state. He was a brilliant military strategist, statesman, and also a gifted Pashto poet.",
            timeline = listOf(
                "1722: Born in Herat/Multan into the Sadozai clan of the Popalzai tribe",
                "1747: Elected supreme leader at the historic Loya Jirga at Sher-e-Surkh near Kandahar",
                "1757: Consolidated power across Khorasan, Punjab, and Sindh",
                "1761: Commanded victory at the Third Battle of Panipat",
                "1772: Passed away in Maruf, Kandahar; interred in the grand Shrine of the Cloak of the Prophet"
            ),
            achievements = listOf(
                "Established the sovereign Afghan state extending from the Amu Darya to the Indian Ocean",
                "Instituted the consultative Council of Chiefs, balancing royal authority with tribal governance",
                "Composed a celebrated Diwan of classical Pashto romantic and patriotic poetry"
            ),
            importantWorks = listOf(
                "Diwan-e-Ahmad Shah Durrani (Pashto Poetry Diwan)"
            ),
            associatedPlaces = listOf("Kandahar", "Herat", "Kabul", "Peshawar", "Panipat"),
            historicalImportance = "Revered with the filial title 'Baba' (Father) as the visionary architect of modern Afghan nationhood.",
            quotesOrVerses = listOf(
                "ستا د عشق له وینو ډک شو زما زړه\nد ډیلي تخت هېرومه چې را یاد کړم زما د ښکلې پښتونخوا د غرونو سرونه"
            )
        ),
        Person(
            id = "bacha_khan",
            nameEn = "Khan Abdul Ghaffar Khan (Bacha Khan)",
            namePs = "خان عبدالغفار خان (باچا خان / فخر افغان)",
            nameUr = "خان عبدالغفار خان (باچا خان)",
            era = "1890 – 1988 CE",
            titlePs = "فخرِ افغان او د عدم تشدد لارښود (Pride of the Afghans, Apostle of Nonviolence)",
            biography = "Abdul Ghaffar Khan, affectionately known as Bacha Khan, led the Khudai Khidmatgar ('Servants of God') movement. He converted warrior tribes into the world's first nonviolent unarmed civil resistance movement for independence, education, and social reform.",
            timeline = listOf(
                "1890: Born in Utmanzai, Charsadda (Peshawar Valley)",
                "1921: Founded the Anjuman-e-Islah-e-Afghania to spread schools and education in rural villages",
                "1929: Formed the Khudai Khidmatgar nonviolent organization ('Red Shirts')",
                "1930: Commanded the famous Qissa Khwani peaceful protest in Peshawar",
                "1988: Passed away in Peshawar; per his will, laid to rest in Jalalabad, Afghanistan"
            ),
            achievements = listOf(
                "Enrolled over 100,000 Pashtun men and women into a discipline of strict nonviolence",
                "Championed women's education, eradication of blood feuds, and civic self-reliance",
                "Awarded the Bharat Ratna in 1987 and nominated for the Nobel Peace Prize"
            ),
            importantWorks = listOf(
                "Zama Zhwand au Jaddo-Jahad (My Life and Struggle - Autobiography)",
                "Pakhtun Magazine (Monthly social reform journal, launched 1928)"
            ),
            associatedPlaces = listOf("Utmanzai", "Charsadda", "Peshawar", "Jalalabad", "Dera Ismail Khan"),
            historicalImportance = "A global icon of nonviolence who proved that the ancient Pashtun culture embraces moral courage and social justice above armed conflict.",
            quotesOrVerses = listOf(
                "عدم تشدد د کمزورو وسله نه ده، دا د هغو زړورو لاره ده چې خپل هدف ته په پاک نیت رسېږي."
            )
        ),
        Person(
            id = "ajmal_khattak",
            nameEn = "Ajmal Khattak",
            namePs = "اجمل خټک",
            nameUr = "اجمل خٹک",
            era = "1925 – 2010 CE",
            titlePs = "د ولس انقلابي شاعر (Revolutionary People's Poet)",
            biography = "Ajmal Khattak was a progressive Pashto poet, intellectual, and democratic politician who combined revolutionary verses with unwavering advocacy for human rights, federalism, and the dignity of the working class.",
            timeline = listOf(
                "1925: Born in Akora Khattak",
                "1940s: Joined the Quit India movement and Khudai Khidmatgar youth",
                "1958: Published his celebrated poetry collection 'Da Ghairat Chagha' (The Cry of Honor)",
                "1973: Exiled to Kabul, where he championed regional democratic thought for 16 years",
                "2010: Passed away in Peshawar; buried in Akora Khattak"
            ),
            achievements = listOf(
                "Penned 'Da Ghairat Chagha', one of the most influential political poetry collections in Pashto",
                "Served as parliamentarian and president of the Awami National Party",
                "Advocated consistently for peaceful dialogue between Pakistan and Afghanistan"
            ),
            importantWorks = listOf(
                "Da Ghairat Chagha (The Cry of Honor)",
                "Kachkol (The Begging Bowl)",
                "Da Wakht Chagha (The Cry of the Era)"
            ),
            associatedPlaces = listOf("Akora Khattak", "Peshawar", "Kabul"),
            historicalImportance = "The voice of 20th-century progressive Pashto consciousness and democratic courage.",
            quotesOrVerses = listOf(
                "زه چې چغې د غیرت وهم بې ځایه خو به نه وي\nزما په وینو کې لا اوس هم د خوشحال ننګونه جوش کړي"
            )
        ),
        Person(
            id = "hamid_baba",
            nameEn = "Abdul Hamid Baba",
            namePs = "عبدالحمید بابا",
            nameUr = "عبدالحمید بابا",
            era = "c. 1660 – 1732 CE",
            titlePs = "د پښتو د نازک خیالۍ بې بېلګه استاز (Master of Nuance)",
            biography = "Abdul Hamid Baba of Masho Khel, Peshawar, was the pioneer of the 'Indian Style' (Sabk-e-Hindi) in Pashto poetry. Renowned for delicate metaphorical ingenuity and crystalline lyrical refinement, he earned the title 'Hameed the Hair-Splitter' (مو شګاف).",
            timeline = listOf(
                "c. 1660: Born in Masho Khel, Peshawar",
                "1690: Traveled through cultural centers of Kandahar and Isfahan",
                "1720: Authored the celebrated love narrative 'Nairang-e-Ishq'",
                "1732: Laid to rest in his native Masho Khel near Peshawar"
            ),
            achievements = listOf(
                "Introduced intricate metaphysical wit and ornate figures of speech into Pashto verse",
                "Wrote the classical allegory 'Nairang-e-Ishq' (Wonder of Love)",
                "Influenced generations of lyricists across Khyber and southern Afghanistan"
            ),
            importantWorks = listOf(
                "Diwan-e-Hamid Baba",
                "Nairang-e-Ishq (The Spell of Love)",
                "Shah Gada (The King and the Beggar)"
            ),
            associatedPlaces = listOf("Masho Khel", "Peshawar Valley"),
            historicalImportance = "Regarded as the pinnacle of subtle classical aesthetics and high lyrical refinement in Pashto literature.",
            quotesOrVerses = listOf(
                "د یار د زلفو تار مې په زړه پروت دی\nلکه چې بند په ځنځیرونو کوم مجنون وي"
            )
        ),
        Person(
            id = "ghani_khan",
            nameEn = "Ghani Khan (Abdul Ghani Khan)",
            namePs = "عبدالغني خان (لیونی فیلسوف)",
            nameUr = "غنی خان",
            era = "1914 – 1996 CE",
            titlePs = "د ښکلا، مستۍ او فلسفې شاعر (The Mad Philosopher)",
            biography = "Son of Bacha Khan, Ghani Khan was an eccentric genius—poet, philosopher, painter, and sculptor. His poetry explored modernism, human freedom, divine beauty, sorrow, and irreverent spiritual joy.",
            timeline = listOf(
                "1914: Born in Utmanzai, Charsadda",
                "1930s: Studied art and sculpture at Shantiniketan under Rabindranath Tagore, and sugar technology in the USA",
                "1948-1954: Incarcerated for his progressive views; composed prison masterworks",
                "1996: Passed away and buried in Utmanzai; his memorial stands in Charsadda"
            ),
            achievements = listOf(
                "Modernized Pashto verse with existential philosophical themes",
                "Combined visual arts (painting/sculpture) with lyrical mastery",
                "Published 'Da Panjray Chaghar' (Chirping of the Cage) written during imprisonment"
            ),
            importantWorks = listOf(
                "Da Panjray Chaghar (Prison verses)",
                "Kulliyat-e-Ghani Khan",
                "The Pathans: A Sketch (English prose work)"
            ),
            associatedPlaces = listOf("Utmanzai", "Charsadda", "Peshawar", "Kolkata"),
            historicalImportance = "One of the most beloved modern Pashto poets whose unconventional philosophy continues to inspire youth.",
            quotesOrVerses = listOf(
                "ای زما د حسن خدایه، ته خو واویه چې څه یې؟\nیو پټ راز یې د رازونو که ښکاره د ګل په خندا کې؟"
            )
        ),
        Person(
            id = "sher_shah_suri",
            nameEn = "Sher Shah Suri (Farid Khan)",
            namePs = "شېر شاه سوري",
            nameUr = "شیر شاہ سوری",
            era = "1486 – 1545 CE",
            titlePs = "د عدل او اصلاحاتو ستر امپراتور (Architect of the Grand Trunk Road)",
            biography = "A Pashtun chieftain from the Sur tribe, Sher Shah Suri defeated Humayun to establish the Suri Empire in North India. He revolutionized administrative, currency (introducing the Rupiya), revenue, and transport systems.",
            timeline = listOf(
                "1486: Born in Sasaram, Bihar",
                "1539: Defeated Mughal Emperor Humayun at the Battle of Chausa",
                "1540: Crowned Sultan of Delhi and ruler of North India",
                "1541-1545: Reconstructed the 2,500-km Grand Trunk Road (Shahrah-e-Azam) connecting Chittagong, Kabul, and Peshawar",
                "1545: Passed away during the siege of Kalinjar"
            ),
            achievements = listOf(
                "Constructed the historic Grand Trunk Road with rest houses (Sarai) and trees every two miles",
                "Introduced the standard silver coin named 'Rupiya' (origin of modern Rupee)",
                "Built Rohtas Fort, a UNESCO World Heritage military fortress",
                "Established strict rule of law and corruption-free tax assessments"
            ),
            importantWorks = listOf(
                "Grand Trunk Road (Engineering Masterpiece)",
                "Rohtas Fort",
                "Sasaram Tomb Architecture"
            ),
            associatedPlaces = listOf("Khyber", "Peshawar", "Rohtas", "Delhi", "Sasaram"),
            historicalImportance = "Considered by historians as one of the finest administrators in world history whose institutions shaped subsequent states.",
            quotesOrVerses = listOf(
                "عدل تر ټولو لوی عبادت دی، ځکه چې بې له عدله هېڅ حکومت نه شي پاتې کېدای."
            )
        )
    )

    val historicalPlaces = listOf(
        Place(
            id = "bala_hisar_peshawar",
            nameEn = "Bala Hisar Fort",
            namePs = "د بالاحصار کلا (پېښور)",
            nameUr = "قلعہ بالا حصار (پشاور)",
            region = "Peshawar",
            historicalBackground = "One of the oldest military strongholds in South Asia. Originally fortified in the ancient Gandhara period, rebuilt by Babur in 1526 and restored by the Durrani monarchs as their winter royal capital.",
            majorEvents = listOf(
                "Winter residence of the Afghan Durrani emperors (1747-1818)",
                "Rebuilt by Afghan Emperor Timur Shah Durrani",
                "Captured and renovated under Hari Singh Nalwa in 1834"
            ),
            architectureHeritage = "Massive brick ramparts standing 92 feet high across 10 acres, commanding a panoramic view of the entire Peshawar Valley.",
            culturalImportance = "The iconic physical symbol of Peshawar's endurance across three millennia of imperial crossroads.",
            currentStatus = "Headquarters of the Frontier Corps; museum galleries open to cultural tours."
        ),
        Place(
            id = "qissa_khwani_bazaar",
            nameEn = "Qissa Khwani Bazaar",
            namePs = "د قصه خوانۍ بازار (د کیسه ویونکو کوڅه)",
            nameUr = "قصہ خوانی بازار (پشاور)",
            region = "Peshawar",
            historicalBackground = "Known historically as 'The Storytellers' Street'. Central Asian caravans of silk, carpets, and dry fruits stopped here where professional storytellers recited legends over cups of green Qahwah.",
            majorEvents = listOf(
                "Epicenter of trans-Eurasian trade between Central Asia, Kabul, and Delhi for centuries",
                "1930: Site of the historic Qissa Khwani massacre where nonviolent Khudai Khidmatgar demonstrated immense sacrifice"
            ),
            architectureHeritage = "Intricately carved wooden balconies (Jharokas), historic tea stalls, traditional brass and book shops.",
            culturalImportance = "The cultural soul of historic Peshawar, celebrated in travelogues from Samarkand to Rome.",
            currentStatus = "Vibrant active heritage commercial center famous for green tea, kebabs, and traditional publishers."
        ),
        Place(
            id = "mahabat_khan_mosque",
            nameEn = "Mahabat Khan Mosque",
            namePs = "د مهابت خان جومات",
            nameUr = "مہابت خان مسجد",
            region = "Peshawar",
            historicalBackground = "Built in 1630 CE by Nawab Mahabat Khan, the Mughal governor of Peshawar under Emperor Shah Jahan and Aurangzeb.",
            majorEvents = listOf(
                "Surviving architectural gem of classical Mughal Islamic design west of the Indus",
                "Used as a watchtower during the 1830s Sikh era"
            ),
            architectureHeritage = "Pure white marble courtyard, central ablution pool, three fluted domes, and exquisite Persian fresco arabesques.",
            culturalImportance = "Peshawar's foremost architectural sanctuary of spirituality and classical Islamic artistry.",
            currentStatus = "Fully functioning historic congregational mosque; major heritage landmark."
        ),
        Place(
            id = "khyber_pass",
            nameEn = "The Historic Khyber Pass",
            namePs = "د خیبر تاریخي دره",
            nameUr = "درۂ خیبر",
            region = "Khyber",
            historicalBackground = "A 53-kilometer mountain pass through the Spin Ghar (White Mountains). For millennia, it was the gateway for empires, religions, and silk traders moving between Central Asia and the Indian subcontinent.",
            majorEvents = listOf(
                "Passage of Alexander the Great's generals in 326 BCE",
                "Entry route of Babur, Ahmad Shah Durrani, and centuries of Silk Road caravans",
                "Epic battles during the Anglo-Afghan Wars (1838–1919)"
            ),
            architectureHeritage = "Bab-e-Khyber (Gateway to Khyber), Ali Masjid Fort, Shagai Fort, and the marvel of the Khyber Railway line built in 1925.",
            culturalImportance = "Synonymous with Pashtun bravery, tribal sovereignty, and geographic destiny.",
            currentStatus = "Active international highway connecting Pakistan with Afghanistan via Torkham."
        ),
        Place(
            id = "takht_i_bahi",
            nameEn = "Takht-i-Bahi Buddhist Monastery",
            namePs = "تخت باهي (د ګندهارا لرغونی صومعه)",
            nameUr = "تخت بھائی (مردان)",
            region = "Mardan",
            historicalBackground = "A 1st-century CE monastic complex atop a scenic 500-foot crest in the Mardan district, considered the most complete Gandhara Buddhist monastery in existence.",
            majorEvents = listOf(
                "Constructed during the Parthian and Kushan eras (1st – 7th century CE)",
                "Preserved against destruction due to its secluded mountain geography",
                "Declared a UNESCO World Heritage Site in 1980"
            ),
            architectureHeritage = "Stupa court with votive stupas, monastic cells, underground meditation chambers, and covered corridors.",
            culturalImportance = "Witness to the syncretic Greco-Buddhist art and philosophy that blossomed in the Pashtun valley of Peshawar and Mardan.",
            currentStatus = "UNESCO World Heritage Site with an informative archaeological park."
        ),
        Place(
            id = "swat_valley",
            nameEn = "Swat Valley (Uddiyana)",
            namePs = "د سوات تاریخي او ښکلې دره",
            nameUr = "وادی سوات",
            region = "Swat",
            historicalBackground = "Historically known as Uddiyana ('Garden'), Swat was a sacred cradle of Vajrayana Buddhism, ancient Gandhara monasteries, and the princely Yousafzai State of Swat.",
            majorEvents = listOf(
                "Alexander the Great's sieges of Massaga and Bazira (327 BCE)",
                "Site of Butkara Stupa, one of the oldest in the world built by Ashoka",
                "Autonomous Yusufzai state renowned for education and hospitals (1917–1969)"
            ),
            architectureHeritage = "Carved rock Buddha reliefs (Jahanabad Buddha), Butkara stupas, Saidu Sharif royal palace, and white marble mosques.",
            culturalImportance = "Celebrated as the Switzerland of the East and the heartland of Yousafzai Pashto elegance.",
            currentStatus = "Thriving cultural tourism hub and archaeological paradise."
        ),
        Place(
            id = "kandahar_shrine_cloak",
            nameEn = "Shrine of the Cloak & Ahmad Shah Tomb",
            namePs = "د خرقې مبارکې زیارت او د احمد شاه بابا مقبره",
            nameUr = "زیارت خرقہ شریفہ اور مزار احمد شاہ درانی (قندھار)",
            region = "Kandahar",
            historicalBackground = "Located in the heart of Kandahar, housing the revered Cloak (Khirqa) brought by Ahmad Shah Durrani from Bukhara in 1768, adjacent to the octagonal tomb of the empire's founder.",
            majorEvents = listOf(
                "Deposit of the Cloak of the Prophet by Ahmad Shah Durrani in 1768",
                "Construction of the magnificent turquoise octagonal mausoleum in 1772"
            ),
            architectureHeritage = "Hand-painted lapis lazuli tiles, Afghan floral stucco mosaics, intricate mirror-work domes.",
            culturalImportance = "The spiritual center of southern Pashtun culture and Afghan sovereignty.",
            currentStatus = "Active national historical monument and sacred sanctuary."
        ),
        Place(
            id = "kabul_bala_hisar",
            nameEn = "Bala Hissar & Babur's Gardens (Kabul)",
            namePs = "د کابل بالاحصار او باغ بابر",
            nameUr = "کابل بالاحصار اور باغ بابر",
            region = "Kabul",
            historicalBackground = "The ancient citadel of Kabul guarding the city from the Sherdarwaza mountains, together with the 16th-century terraced paradise gardens of Babur.",
            majorEvents = listOf(
                "Original 5th-century Hephthalite fortress expanded by Mughal and Afghan rulers",
                "Capital of Timur Shah Durrani from 1776 onward"
            ),
            architectureHeritage = "Terraced water channels, marble pavilions, restored historical defensive stone ramparts.",
            culturalImportance = "Emblematic of Kabul's perennial role as an intellectual and political crossroad of Asia.",
            currentStatus = "Restored through the Aga Khan Cultural Services; vibrant public cultural park."
        )
    )

    val ancientPeshawarTimeline = listOf(
        HistoricalEvent(
            id = "pesh_ancient",
            periodDate = "6th Century BCE",
            eventTitleEn = "Ancient Pushkalavati & Purushapura",
            eventTitlePs = "پخوانۍ پوشکلاوتي او پروشاپوره",
            keyPeople = listOf("Darius the Great", "Herodotus"),
            place = "Peshawar Valley / Charsadda",
            description = "The ancient capital of Gandhara (Pushkalavati / Charsadda) and the rising metropolis of Purushapura (modern Peshawar) were incorporated as the 7th satrapy of the Persian Achaemenid Empire.",
            historicalContext = "Trade caravans connected the valley with Babylon, Persepolis, and Taxila."
        ),
        HistoricalEvent(
            id = "pesh_gandhara",
            periodDate = "1st – 2nd Century CE",
            eventTitleEn = "Kushan Era & Kanishka's Grand Stupa",
            eventTitlePs = "د کوشاني دور پرتم او د کانیشکا ستر سټوپا",
            keyPeople = listOf("Emperor Kanishka I", "Buddhist monks"),
            place = "Ganj Gate, Old Peshawar",
            description = "Emperor Kanishka made Purushapura the imperial capital of the vast Kushan Empire and built the towering Kanishka Stupa, celebrated by Chinese pilgrims Xuanzang and Faxian as the tallest architectural wonder in Asia.",
            historicalContext = "Birth of Greco-Buddhist Gandharan art; bronze, schist, and gold sculptures exported along the Silk Road."
        ),
        HistoricalEvent(
            id = "pesh_durrani",
            periodDate = "1747 – 1818 CE",
            eventTitleEn = "The Afghan Durrani Winter Capital",
            eventTitlePs = "د دراني افغان امپراتورۍ ژمنۍ پلازمېنه",
            keyPeople = listOf("Ahmad Shah Durrani", "Timur Shah Durrani"),
            place = "Bala Hisar Fort, Peshawar",
            description = "Peshawar served as the flourishing winter capital of the Durrani Empire. Gardens flourished at Wazir Bagh and Shahi Bagh, poets thrived, and Bala Hisar was revitalized.",
            historicalContext = "The cultural golden age linking Kabul, Kandahar, and Peshawar under unified Pashtun sovereign rule."
        ),
        HistoricalEvent(
            id = "pesh_sikh",
            periodDate = "1834 – 1849 CE",
            eventTitleEn = "Sikh Rule & Nalwa's Construction",
            eventTitlePs = "د سکهانو دوره او نظامي بدلونونه",
            keyPeople = listOf("Hari Singh Nalwa", "Maharaja Ranjit Singh"),
            place = "Bala Hisar, Peshawar Gates",
            description = "Following the battle of Nowshera, Sikh forces controlled the city. General Hari Singh Nalwa refortified Bala Hisar with current brickwork and built defensive city walls.",
            historicalContext = "Characterized by frequent clashes with surrounding Pashtun tribes under Sayyid Ahmad and tribal lashkars."
        ),
        HistoricalEvent(
            id = "pesh_british",
            periodDate = "1849 – 1947 CE",
            eventTitleEn = "Colonial Era & Khudai Khidmatgar Resistance",
            eventTitlePs = "انګلیسي استعمار او د خدايي خدمتګارانو سوله ییز پاڅون",
            keyPeople = listOf("Bacha Khan", "Sir Sahibzada Abdul Qayyum"),
            place = "Peshawar Cantonment, Qissa Khwani, Islamia College",
            description = "The British fortified the frontier and built the railway through the Khyber Pass. Simultaneously, Islamia College was founded in 1913, and Bacha Khan led a massive nonviolent civil resistance.",
            historicalContext = "Establishment of modern educational institutions alongside political struggles for frontier rights."
        ),
        HistoricalEvent(
            id = "pesh_modern",
            periodDate = "1947 – Present",
            eventTitleEn = "Modern Peshawar Metropolis",
            eventTitlePs = "نننی پېښور: د پوهې او کلتور مرکز",
            keyPeople = listOf("Scholars", "Poets", "Entrepreneurs"),
            place = "Greater Peshawar Valley",
            description = "Peshawar has expanded into a bustling university town, medical hub, trade powerhouse, and literary epicenter hosting the Pashto Academy, universities, and arts councils.",
            historicalContext = "A modern vibrant metropolis preserving its ancient 3,000-year soul while embracing digital innovation."
        )
    )

    val historyArticles = listOf(
        HistoryArticle(
            id = "art_gandhara",
            titleEn = "Gandhara Civilization: The Ancient Valley Heritage",
            titlePs = "د ګندهارا تمدن: د اباسین او خیبر ترمنځ لرغونی مدنیت",
            category = "Gandhara",
            summary = "The Gandhara civilization flourished in the Peshawar Valley from the 6th century BCE to the 6th century CE, leaving behind iconic stone carvings, monasteries, and ancient universities.",
            detailedExplanation = "Gandhara was an ancient kingdom centered along the Kabul and Swat rivers in present-day northwestern Pakistan and eastern Afghanistan. It acted as the geographical hub where Greek, Persian, Central Asian, and Indian cultures fused. The archaeological sites of Takht-i-Bahi, Pushkalavati (Charsadda), and Shah-ji-ki-Dheri in Peshawar provide irrefutable proof of its advanced urban planning and sculptural artistry.",
            dates = "c. 600 BCE – 600 CE",
            keyPeople = listOf("Kanishka I", "Ashoka", "Faxian", "Xuanzang"),
            places = listOf("Peshawar", "Mardan", "Swat", "Taxila", "Charsadda"),
            historicalContext = "A vital trade corridor connecting the Mediterranean with China via the Silk Road, leading to unique hybrid art forms.",
            sources = listOf("Archaeological Survey of Pakistan", "Peshawar Museum Records", "UNESCO Gandharan Heritage Reports"),
            reliability = FactStatus.DOCUMENTED_FACT
        ),
        HistoryArticle(
            id = "art_durrani_empire",
            titleEn = "The Durrani Empire and Unified Pashtun Statehood",
            titlePs = "د دراني امپراتورۍ ظهور او د افغان دولت یووالی",
            category = "Durrani period",
            summary = "Founded in 1747 by Ahmad Shah Abdali, the Durrani Empire established the modern boundaries and political institutions of Afghanistan.",
            detailedExplanation = "Following the assassination of Nadir Shah in 1747, a historic Loya Jirga at Sher-e-Surkh near Kandahar elected 25-year-old Ahmad Shah Abdali as the leader of the Afghans. Through nine military campaigns, he expanded the realm to encompass Afghanistan, Pakistan, and parts of eastern Iran and western India. He instituted a governance council with representatives from all major Pashtun and allied confederacies.",
            dates = "1747 – 1823 CE",
            keyPeople = listOf("Ahmad Shah Durrani", "Timur Shah Durrani", "Zaman Shah"),
            places = listOf("Kandahar", "Kabul", "Peshawar", "Herat", "Lahore"),
            historicalContext = "Filled the power vacuum in Central and South Asia, welding disparate tribal confederations into a modern national state.",
            sources = listOf("Tarikh-e-Ahmad Shahi", "Elphinstone: An Account of the Kingdom of Caubul (1815)"),
            reliability = FactStatus.DOCUMENTED_FACT
        ),
        HistoryArticle(
            id = "art_pashto_origins",
            titleEn = "Linguistic Origins of the Pashto Language",
            titlePs = "د پښتو ژبې ژبني او تاریخي ريښې",
            category = "Pashto language history",
            summary = "Pashto belongs to the Eastern Iranian branch of the Indo-European language family, preserving archaic features comparable to Avestan.",
            detailedExplanation = "Linguistic analysis by scholars such as Georg Morgenstierne demonstrates that Pashto shares profound phonological and morphological structures with ancient Eastern Iranian tongues. The preservation of retroflex consonants distinguishes it from Western Iranian tongues. The debate regarding earliest written texts continues among philologists, with 'Pata Khazana' considered by traditionalists as documenting 8th-century poets, while modern Western academia treats it as an 18th-century or later compilation.",
            dates = "Ancient period to Present",
            keyPeople = listOf("Georg Morgenstierne", "Abdul Hai Habibi", "Sir Olaf Caroe"),
            places = listOf("Sulaiman Mountains", "Kandahar", "Peshawar"),
            historicalContext = "Evolution of tribal dialects through pastoral migration and mountain topography into standard literary forms.",
            sources = listOf("Morgenstierne: Indo-Iranian Frontier Languages", "Pashto Academy Journal"),
            reliability = FactStatus.HISTORICAL_INTERPRETATION
        ),
        HistoryArticle(
            id = "art_qissa_khwani_1930",
            titleEn = "The Qissa Khwani Massacre of 1930",
            titlePs = "د ۱۹۳۰ ز کال د قصه خوانۍ تاریخي پېښه",
            category = "Colonial period",
            summary = "The peaceful civil disobedience demonstration by the Khudai Khidmatgars in Peshawar on April 23, 1930, met with British colonial gunfire, inspiring freedom movements.",
            detailedExplanation = "On April 23, 1930, following the arrest of Bacha Khan and other leaders, thousands of unarmed citizens gathered peacefully at the Kabuli Gate entrance to Qissa Khwani Bazaar. British colonial forces deployed armored cars and opened fire on the nonviolent crowd. Notably, soldiers of the 2/18th Royal Garhwal Rifles famously refused orders to shoot at peaceful protesters, exemplifying the moral power of the Khudai Khidmatgar nonviolent pledge.",
            dates = "April 23, 1930",
            keyPeople = listOf("Bacha Khan", "Chander Singh Garhwali", "Abdul Ghaffar"),
            places = listOf("Qissa Khwani Bazaar", "Peshawar", "Kabuli Gate"),
            historicalContext = "A watershed moment in South Asian anti-colonial history that shattered the colonial myth that Pashtuns could only be managed through force.",
            sources = listOf("Patel Enquiry Committee Report (1930)", "Imperial Gazetteers", "Khudai Khidmatgar Archives"),
            reliability = FactStatus.DOCUMENTED_FACT
        )
    )

    val cultureTopics = listOf(
        CultureTopic(
            id = "pashtunwali",
            titleEn = "Pashtunwali: The Unwritten Code of Ethics",
            titlePs = "پښتونوالي: د ژوند دودیز او اخلاقي قانون",
            description = "Pashtunwali is the ancient, unwritten indigenous code of ethics, honor, and customary law that governs individual behavior and tribal community life.",
            keyElements = listOf(
                "Melmastia (Hospitality): Welcoming and protecting any guest regardless of religion, wealth, or origin without expecting anything in return.",
                "Nanawatai (Sanctuary / Reconciliation): Granting forgiveness or asylum when an adversary personally seeks peace at your threshold.",
                "Badal (Justice / Accountability): The obligation to defend honor and balance any wrongful act, often mitigated through Jirga settlements.",
                "Nang (Honor): Upholding the personal and collective integrity of family, community, and homeland.",
                "Sabat (Loyalty / Perseverance): Steadfast devotion to family, comrades, and one's spoken word.",
                "Ghayrat (Courage): Moral and physical bravery in standing against injustice."
            ),
            regionalVariations = "While core concepts like Melmastia are identical from Kandahar to Peshawar, specific restitution formulas and tribal arbitration nuances vary between southern Durrani customary practices and eastern Yusufzai/Karlani traditions.",
            culturalSignificance = "It is the foundational moral bedrock that has preserved social order across centuries without formal state policing."
        ),
        CultureTopic(
            id = "hujra_jirga",
            titleEn = "Hujra and Jirga: Community Institutions",
            titlePs = "حجره او جرګه: د ټولنې ولسي ادارې",
            description = "The Hujra (community guest and council house) and Jirga (council of elders) are the twin democratic pillars of Pashtun village life.",
            keyElements = listOf(
                "The Hujra serves as a youth learning center, guest hall, debate arena, and social salon where Rabab music and poetry are shared.",
                "The Jirga is an egalitarian assembly where disputes are resolved through consensus, precedent, and democratic negotiation.",
                "Decisions made by a Jirga are morally binding and enforced through collective community sanction rather than coercive force."
            ),
            regionalVariations = "In urban centers like Peshawar and Kabul, traditional Hujras have evolved into cultural clubs and community centers, while retaining their hospitality roots.",
            culturalSignificance = "An ancient indigenous model of participatory democracy, peaceful conflict resolution, and oral governance."
        ),
        CultureTopic(
            id = "attan_dance",
            titleEn = "Attan: The National Folk Dance",
            titlePs = "اتڼ: ملي او دودیز نڅا",
            description = "The Attan is a traditional collective circular folk dance performed to the rhythmic beat of the Dhol (drum) and Surna (flute), symbolizing communal harmony, celebration, and unity.",
            keyElements = listOf(
                "Circular synchrony where dancers clap, spin, and move in disciplined harmony.",
                "Historically performed before assemblies or journeys; now central to weddings, Eid, and victory celebrations.",
                "Styles include the Kabuli, Khattak, Wardaki, Waziristani, and Kandahari Attan."
            ),
            regionalVariations = "Waziristani Attan features dynamic fast steps with handkerchiefs; Khattak Attan incorporates graceful sword balances; Kandahari Attan is majestic and measured.",
            culturalSignificance = "The unifying artistic expression performed across all Pashtun communities worldwide."
        ),
        CultureTopic(
            id = "traditional_food",
            titleEn = "Traditional Pashtun Cuisine",
            titlePs = "دودیز خواړه: د پښتونخوا خوندور خوندونه",
            description = "Characterized by pure meat, fragrant basmati rice, mild natural spices, fresh fruits, and stone-baked flatbreads.",
            keyElements = listOf(
                "Chapli Kebab: Spiced minced beef patties pan-fried in bone marrow, hailing from Peshawar and Mardan.",
                "Kabuli Pulao: Long-grain rice crowned with caramelized carrots, raisins, and tender lamb shank.",
                "Dampukht / Shinwari Tikka: Slow-cooked meat seasoned purely with salt and its own natural fat.",
                "Rosh: Succulent meat cooked on low heat inside an airtight earthen pot.",
                "Bolani / Gandana: Stuffed griddle breads filled with wild leeks, potatoes, and herbs.",
                "Green Tea (Qahwah): Cardamom-infused green tea, customarily served after every meal."
            ),
            regionalVariations = "Peshawar is famed for piquant spiced street kebabs, while Kandahari and Quetta cuisine emphasizes pure roasted lamb with subtle spices.",
            culturalSignificance = "Sharing food is an integral manifestation of Melmastia, where guests are always served the most bountiful portions."
        )
    )

    val literatureItems = listOf(
        LiteraryWork(
            id = "landay",
            titleEn = "The Landay: Pashto Folk Couplets",
            titlePs = "لنډۍ / ټپې: د پښتنو ولسي دوه بیتونه",
            author = "Anonymous (Predominantly Pashtun Women)",
            genre = "Oral Folk Poetry",
            period = "Ancient to Present",
            sampleText = "که په میوند کې شهید نه شوې\nخدایږو لالیه بې ننګۍ ته دې ساتینه",
            analysis = "A unique 22-syllable unrhymed two-line poetic form (9 syllables in line one, 13 in line two). Typically sung without musical accompaniment or with Rabab, it expresses love, grief, anti-war sentiment, and social critique with piercing emotional clarity."
        ),
        LiteraryWork(
            id = "ghazal_form",
            titleEn = "The Classical Pashto Ghazal",
            titlePs = "د پښتو غزل او قافیه",
            author = "Classical & Contemporary Masters",
            genre = "Lyrical Ghazal",
            period = "17th Century to Modern Era",
            sampleText = "چې په حسن او په ښکلا کې دې سیال نشته\nزه به ولې ستا په مینه کې بې حال نه یم",
            analysis = "The premier poetic vehicle for metaphysical mysticism, romance, and philosophical introspection, perfected by Rahman Baba, Khushal Khan, and Hamid Baba."
        ),
        LiteraryWork(
            id = "proverbs_mataluna",
            titleEn = "Pashto Proverbs (Mataloona)",
            titlePs = "پښتو متلونه (د عقل او حکمت خبرې)",
            author = "Collective Wisdom",
            genre = "Proverbs / Aphorisms",
            period = "Centuries of Oral Heritage",
            sampleText = "خپل عمل د لارې مل\n(One's own deeds are one's companion on the path)",
            analysis = "A dense treasury of ethical wisdom guiding social relations, patience, justice, and human nature."
        )
    )

    val dictionaryWords = listOf(
        DictionaryWord(
            id = "melmastia",
            pashto = "مېلمستیا",
            urdu = "مہمان نوازی",
            english = "Hospitality, the act of entertaining guests warmly",
            pronunciation = "Mel-mas-ti-ya",
            partOfSpeech = "Noun (Feminine)",
            examplePashto = "مېلمستیا د پښتنو د کلتور تر ټولو ښکلې ځانګړنه ده.",
            exampleEnglish = "Hospitality is the most beautiful hallmark of Pashtun culture.",
            synonyms = listOf("مېلمه پالنه", "عزت کول")
        ),
        DictionaryWord(
            id = "nang",
            pashto = "ننګ",
            urdu = "غیرت، حمیت، وقار",
            english = "Honor, dignity, collective chivalry",
            pronunciation = "Nang",
            partOfSpeech = "Noun (Masculine)",
            examplePashto = "خوشحال خان خټک د افغان د ننګ لپاره توره وتړله.",
            exampleEnglish = "Khushal Khan Khattak girded his sword for the honor of the Afghans.",
            synonyms = listOf("غیرت", "شرف", "پښتو")
        ),
        DictionaryWord(
            id = "hujra",
            pashto = "حجره",
            urdu = "بیٹھک، مہمان خانہ",
            english = "Community guesthouse, village gathering salon",
            pronunciation = "Huj-ra",
            partOfSpeech = "Noun (Feminine)",
            examplePashto = "د کلي په حجره کې زاړه او واړه د رباب نغمې اوري.",
            exampleEnglish = "In the village hujra, young and old listen to the tunes of the rabab.",
            synonyms = listOf("دېره", "مېلمستون")
        ),
        DictionaryWord(
            id = "watan",
            pashto = "وطن",
            urdu = "وطن، مادروطن",
            english = "Homeland, native country",
            pronunciation = "Wa-tan",
            partOfSpeech = "Noun (Masculine)",
            examplePashto = "د وطـن مینه د هر انسان په فطرت کې ده.",
            exampleEnglish = "Love for one's homeland is ingrained in human nature.",
            synonyms = listOf("هېواد", "ماتره خاوره")
        ),
        DictionaryWord(
            id = "stare_mashe",
            pashto = "ستړي مه شئ",
            urdu = "تھکے نہ ہوں (خوش آمدید / سلام)",
            english = "May you not be tired (Traditional greeting / welcome)",
            pronunciation = "Sta-re Ma-she",
            partOfSpeech = "Greeting Phrase",
            examplePashto = "ستړي مه شئ ورور جانه، هر کله راشئ!",
            exampleEnglish = "May you not be tired dear brother, welcome anytime!",
            synonyms = listOf("هر کله راشئ", "ښه راغلاست")
        ),
        DictionaryWord(
            id = "khar_khala",
            pashto = "ښه چارې",
            urdu = "اچھے کام، الوداعی دعا",
            english = "Good tidings, well wishes",
            pronunciation = "Kha Chare",
            partOfSpeech = "Phrase",
            examplePashto = "په مخه مو ښه، ښه چارې او روغ پاتې شئ.",
            exampleEnglish = "Farewell, good tidings, and stay healthy.",
            synonyms = listOf("په خیر لاړ شئ", "روغ شئ")
        ),
        DictionaryWord(
            id = "dost",
            pashto = "ملګری",
            urdu = "دوست، ساتھی",
            english = "Friend, companion",
            pronunciation = "Mal-ga-ray",
            partOfSpeech = "Noun (Masculine)",
            examplePashto = "ښه ملګری د سختۍ په ورځ پېژندل کېږي.",
            exampleEnglish = "A true friend is recognized on the day of hardship.",
            synonyms = listOf("یار", "اشنا", "انډیوال")
        ),
        DictionaryWord(
            id = "adab",
            pashto = "ادب",
            urdu = "ادب، اخلاق، لٹریچر",
            english = "Literature, courtesy, respect",
            pronunciation = "A-dab",
            partOfSpeech = "Noun (Masculine)",
            examplePashto = "پښتو ادب د پېړیو پخوانۍ فولکلوري شتمني لري.",
            exampleEnglish = "Pashto literature possesses centuries-old folkloric wealth.",
            synonyms = listOf("فرهنګ", "اخلاق", "پوهه")
        ),
        DictionaryWord(
            id = "zmaray",
            pashto = "زمری",
            urdu = "شیر",
            english = "Lion, symbol of valor",
            pronunciation = "Zma-ray",
            partOfSpeech = "Noun (Masculine)",
            examplePashto = "زمری د ځنګل پاچا او د زړورتیا نښه ده.",
            exampleEnglish = "The lion is the king of the forest and a symbol of bravery.",
            synonyms = listOf("شیر", "زړور")
        ),
        DictionaryWord(
            id = "pohana",
            pashto = "پوهنه",
            urdu = "علم، تعلیم، دانش",
            english = "Knowledge, education, wisdom",
            pronunciation = "Po-ha-na",
            partOfSpeech = "Noun (Feminine)",
            examplePashto = "پوهنه د ژوند د پرمختګ تر ټولو روښانه څراغ دی.",
            exampleEnglish = "Knowledge is the brightest lamp for life's advancement.",
            synonyms = listOf("علم", "دانش", "معرفت")
        )
    )

    val dialectEntries = listOf(
        DialectEntry(
            id = "d_good",
            word = "ښه (Good / Well)",
            dialectName = "Peshawari / Yusufzai (Northern)",
            variation = "Kha (ښ = Kh / خ غوندې)",
            meaning = "Good, fine, well",
            pronunciation = "Kha",
            exampleSentence = "دا ډېر ښه (Kha) کتاب دی."
        ),
        DialectEntry(
            id = "d_good_kandahar",
            word = "ښه (Good / Well)",
            dialectName = "Kandahari (Southern)",
            variation = "Sha (ښ = Sh / ش غوندې سخت)",
            meaning = "Good, fine, well",
            pronunciation = "Sha",
            exampleSentence = "دا ډېر ښه (Sha) کتاب دی."
        ),
        DialectEntry(
            id = "d_water",
            word = "اوبه (Water)",
            dialectName = "Central / Nangarhari",
            variation = "Oba",
            meaning = "Water",
            pronunciation = "O-ba",
            exampleSentence = "تنده مې ده، لږې اوبه راکړه."
        ),
        DialectEntry(
            id = "d_waziri_water",
            word = "اوبه (Water)",
            dialectName = "Waziri (Southern Tribal)",
            variation = "Ebe / Yoba",
            meaning = "Water (Vowel shift characteristic of Waziri)",
            pronunciation = "E-be",
            exampleSentence = "Waziri Pashto shifts vowels (a->o, o->e)."
        ),
        DialectEntry(
            id = "d_afridi_accent",
            word = "څنګه یې (How are you)",
            dialectName = "Afridi (Khyber / Tirah)",
            variation = "Tsinga ye (Distinctive intonation)",
            meaning = "How are you doing",
            pronunciation = "Tsin-ga ye",
            exampleSentence = "وروره څنګه یې، روغ جوړ یې؟"
        )
    )

    val regionComparisons = listOf(
        RegionComparison(
            id = "reg_peshawar",
            regionNameEn = "Peshawar Valley & Northern Pakhtunkhwa",
            regionNamePs = "پېښور دره او شمالي پښتونخوا",
            country = "Pakistan",
            primaryDialect = "Yusufzai / Northern Pashto ('Kha' variant)",
            traditionalFood = "Chapli Kebab, Charsi Tikka, Kabuli Pulao, Paiwakh",
            clothingStyle = "Fine Peshawari Chappal, embroidered Kurta, waistcoat, Pakol/Kulla",
            musicTraditions = "Classical Rabab and Mangay, Ghazal singing, radio archives",
            poeticStyles = "Classical Ghazal, modern Nazm, progressive literary movements",
            keyTraditions = "Hujra culture, story-telling, inter-tribal hospitality, university education",
            majorCities = listOf("Peshawar", "Mardan", "Charsadda", "Swabi", "Nowshera"),
            historicalDevelopment = "Epicenter of Gandhara civilization, Durrani winter court, and modern Pashto academic research."
        ),
        RegionComparison(
            id = "reg_kandahar",
            regionNameEn = "Kandahar & Southern Region",
            regionNamePs = "کندهار او سوېلي حوزه",
            country = "Afghanistan",
            primaryDialect = "Southern / Kandahari Pashto ('Sha' and 'Zha' variant)",
            traditionalFood = "Kandahari pomegranate delicacies, Landhi (cured lamb), Shornakhod",
            clothingStyle = "Kandahari Khamak (fine silk hand-embroidery), felt coats, traditional turban (Lungee)",
            musicTraditions = "Kandahari Attan, patriotic epics, classical folkloric ballads",
            poeticStyles = "Traditional rhythmic landay, epic mathnawis, devotional praise",
            keyTraditions = "Mirwais Khan and Ahmad Shah Baba historical reverence, grape arbor cultivation",
            majorCities = listOf("Kandahar", "Lashkar Gah", "Tarin Kot", "Spin Boldak"),
            historicalDevelopment = "Birthplace of the modern Afghan nation-state under Ahmad Shah Durrani in 1747."
        ),
        RegionComparison(
            id = "reg_eastern_kabul",
            regionNameEn = "Kabul & Eastern Nangarhar",
            regionNamePs = "کابل او ختیځه حوزه (ننګرهار، لغمان، کونړ)",
            country = "Afghanistan",
            primaryDialect = "Eastern / Central Pashto (Nangarhari / Jalalabadi)",
            traditionalFood = "Nangarhari sweet oranges, river fish, Chapli kebabs, rice",
            clothingStyle = "Light cotton Peran Tunban with open embroidered collars",
            musicTraditions = "Rich classical Afghan fusion, harmonium and tabla, festive Attan",
            poeticStyles = "Naranj Gul (Orange Blossom) annual poetry festival, romantic lyrics",
            keyTraditions = "Spring poetry symposiums, lush river valley orchards, trade with Khyber",
            majorCities = listOf("Jalalabad", "Kabul", "Mihtarlam", "Asadabad"),
            historicalDevelopment = "Gateway connecting the high plateaus of Kabul with the fertile Peshawar basin."
        )
    )

    val learningLessons = listOf(
        Lesson(
            id = "les_1_alphabet",
            titleEn = "Lesson 1: Pashto Alphabet Essentials",
            titlePs = "۱ درس: د پښتو الفبا ځانګړي توري",
            category = "Alphabet",
            contentSummary = "Pashto has 44 letters. It includes all Arabic and Persian letters plus unique sounds represented by dots and loops (ټ, ډ, ړ, ڼ, ښ, ږ, څ, ځ, and the 5 Ye forms).",
            items = listOf(
                LessonItem("ټ", "Tte (retroflex T)", "Hard T sound as in 'toy'", "ٹ (جیسے ٹماٹر)", "Tongue curled against the palate"),
                LessonItem("ډ", "Ddal (retroflex D)", "Hard D sound as in 'door'", "ڈ (جیسے ڈول)", "Retroflex D consonant"),
                LessonItem("ړ", "Rre (retroflex R)", "Flapped R sound", "ڑ (جیسے پہاڑ)", "Curled tongue flap"),
                LessonItem("ڼ", "Noon (retroflex N)", "Nasal retroflex N", "ن غنہ یا اڑنگ", "Found in words like کڼ (deaf)"),
                LessonItem("ښ", "Kheen / Sheen", "Sh in South, Kh in North", "ش یا خ نما صوت", "ښه (Kha / Sha)"),
                LessonItem("ږ", "Zhe / Ge", "Zh in South, G in North", "ژ یا گ نما صوت", "ږیره (Geera / Zheera - Beard)"),
                LessonItem("څ", "Tse", "Ts sound as in 'tsunami'", "ث/تس", "څنګه (Tsinga - How)"),
                LessonItem("ځ", "Dze", "Dz sound as in 'adze'", "ذ/دز", "ځوان (Dzwan - Youth)")
            )
        ),
        Lesson(
            id = "les_2_greetings",
            titleEn = "Lesson 2: Daily Greetings & Etiquette",
            titlePs = "۲ درس: ورځني سلامونه او روغبړ",
            category = "Greetings",
            contentSummary = "Pashtun greetings are famous for their warmth, repetitive inquiries into health, family, and well-being.",
            items = listOf(
                LessonItem("سلام علیکم", "Salam Alaykum", "Peace be upon you", "السلام علیکم", "Universal greeting"),
                LessonItem("ستړي مه شئ", "Stare Mashe", "May you not be tired (Welcome)", "تھکے نہ ہوں (خوش آمدید)", "Signature Pashto greeting"),
                LessonItem("خوار مه شئ", "Khwar Mashe", "May you never be in distress", "پریشان نہ ہوں", "Polite response to Stare Mashe"),
                LessonItem("څنګه یاست؟", "Tsinga Yast?", "How are you? (Polite/Plural)", "آپ کیسے ہیں؟", "Common inquiry"),
                LessonItem("ډېر ښه یم، مننه", "Deyr kha yam, manana", "I am very well, thank you", "میں بالکل ٹھیک ہوں، شکریہ", "Warm answer"),
                LessonItem("په مخه مو ښه", "Pa makha mo kha", "Farewell / May your path be good", "خدا حافظ / الوداع", "Used when parting")
            )
        ),
        Lesson(
            id = "les_3_numbers",
            titleEn = "Lesson 3: Numbers (۱ تر ۱۰)",
            titlePs = "۳ درس: عددونه او شمېرې",
            category = "Numbers",
            contentSummary = "Count from 1 to 10 in clear Pashto.",
            items = listOf(
                LessonItem("یو (۱)", "Yau", "One", "ایک"),
                LessonItem("دوه (۲)", "Dwa", "Two", "دو"),
                LessonItem("درې (۳)", "Dre", "Three", "تین"),
                LessonItem("څلور (۴)", "Tsalor", "Four", "چار"),
                LessonItem("پنځه (۵)", "Pinza", "Five", "پانچ"),
                LessonItem("شپږ (۶)", "Shpag", "Six", "چھ"),
                LessonItem("اووه (۷)", "Owa", "Seven", "سات"),
                LessonItem("اته (۸)", "Ata", "Eight", "آٹھ"),
                LessonItem("نهه (۹)", "Naha", "Nine", "نو"),
                LessonItem("لس (۱۰)", "Las", "Ten", "دس")
            )
        )
    )

    val quizQuestions = listOf(
        QuizQuestion(
            id = "q1",
            category = "History",
            difficulty = "Easy",
            questionEn = "Who was elected as the leader of the Afghans at the Sher-e-Surkh Loya Jirga in 1747?",
            questionPs = "په ۱۷۴۷ ز کال کې د شېر سرخ په لویه جرګه کې د افغانانو مشر څوک وټاکل شو؟",
            options = listOf("Ahmad Shah Durrani", "Mirwais Hotak", "Sher Shah Suri", "Bacha Khan"),
            correctIndex = 0,
            explanation = "Ahmad Shah Abdali Durrani was chosen at age 25 and founded the unified Durrani Empire."
        ),
        QuizQuestion(
            id = "q2",
            category = "Literature",
            difficulty = "Easy",
            questionEn = "Which legendary poet is revered as the Master of Sword and Pen (د تورې او قلم خاوند)?",
            questionPs = "کوم ستر شاعر د تورې او قلم خاوند بلل کېږي؟",
            options = listOf("Rahman Baba", "Khushal Khan Khattak", "Hamid Baba", "Ghani Khan"),
            correctIndex = 1,
            explanation = "Khushal Khan Khattak was both a fearless chieftain and an intellectual giant of Pashto poetry."
        ),
        QuizQuestion(
            id = "q3",
            category = "Peshawar",
            difficulty = "Medium",
            questionEn = "What is the famous historical street of storytellers in ancient Peshawar called?",
            questionPs = "په لرغوني پېښور کې د کیسه ویونکو تاریخي بازار څه نومېږي؟",
            options = listOf("Khyber Bazaar", "Qissa Khwani Bazaar", "Meena Bazaar", "Namak Mandi"),
            correctIndex = 1,
            explanation = "Qissa Khwani Bazaar is legendary across Central and South Asia as the Street of the Storytellers."
        ),
        QuizQuestion(
            id = "q4",
            category = "Culture",
            difficulty = "Easy",
            questionEn = "In Pashtunwali, what does the fundamental pillar 'Melmastia' mean?",
            questionPs = "په پښتونوالۍ کې د 'مېلمستیا' د اصل مانا څه ده؟",
            options = listOf("Hospitality to all", "Justice", "Mediation", "Sword dance"),
            correctIndex = 0,
            explanation = "Melmastia requires unconditional hospitality and protection for any guest."
        ),
        QuizQuestion(
            id = "q5",
            category = "Geography",
            difficulty = "Medium",
            questionEn = "Takht-i-Bahi, a celebrated UNESCO Gandharan Buddhist site, is located in which district?",
            questionPs = "د تخت باهي نامتو بودايي لرغونی ځای په کومه ولسوالۍ/ضلع کې پروت دی؟",
            options = listOf("Mardan", "Peshawar", "Swat", "Charsadda"),
            correctIndex = 0,
            explanation = "Takht-i-Bahi is situated on a scenic hill crest in the Mardan district of Khyber Pakhtunkhwa."
        )
    )

    val kidsAlphabet = listOf(
        Pair("الف", "انار (Pomegranate) - Anar"),
        Pair("ب", "پیشو (Cat) - Pisho"),
        Pair("پ", "پتنګ (Kite/Butterfly) - Patang"),
        Pair("ت", "توت (Mulberry) - Toot"),
        Pair("ټ", "ټوکرۍ (Basket) - Tokrai"),
        Pair("ج", "جګړه مار نه، بلکې ګلاب (Flower) - Gulab"),
        Pair("چ", "چنار (Plane Tree) - Chenar"),
        Pair("خ", "خرګوښ (Rabbit) - Khargosh"),
        Pair("د", "دروازه (Door) - Darwaza"),
        Pair("ر", "رباب (Rabab Instrument) - Rabab"),
        Pair("ز", "زمری (Lion) - Zmaray")
    )
}
