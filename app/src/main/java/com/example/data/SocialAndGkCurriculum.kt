package com.example.data

import com.example.model.Chapter
import com.example.model.GuideQuestion
import com.example.model.KeyConcept
import com.example.model.QuestionType
import com.example.model.QuizQuestion
import com.example.model.SubjectId

val socialChapters = listOf(
    Chapter(
        id = "soc_1",
        subjectId = SubjectId.SOCIAL,
        number = 1,
        title = "Our Community & Helpers",
        subtitle = "People who keep our neighborhood safe, healthy, and clean",
        readMinutes = 4,
        summary = "A community is a place where families live, work, and help one another. Many everyday heroes—like teachers, doctors, firefighters, farmers, and postal workers—make our neighborhood a wonderful place.",
        keyConcepts = listOf(
            KeyConcept(
                title = "Community Helpers",
                explanation = "Different people do special jobs so everyone has food, education, healthcare, and safety.",
                example = "Farmers grow food, doctors treat illnesses, firefighters put out fires."
            ),
            KeyConcept(
                title = "Respecting Every Job",
                explanation = "Every honest job is important! Sanitation workers keep our streets clean and healthy; builders make safe homes and schools.",
                example = "Saying 'thank you' shows kindness and respect."
            )
        ),
        rememberTip = "In an emergency, know your parents' phone numbers and your local emergency helpline!",
        referenceTitle = "Neighborhood Places",
        referenceRows = listOf(
            "School" to "Teachers help us learn and grow",
            "Hospital / Clinic" to "Doctors and nurses care for the sick",
            "Fire Station" to "Firefighters rescue people and stop fires",
            "Post Office" to "Delivers letters and parcels"
        ),
        guideQuestions = listOf(
            GuideQuestion(
                id = "soc_1_q1",
                type = QuestionType.SHORT_QA,
                prompt = "Who grows the grains, fruits, and vegetables we eat?",
                answer = "Farmers grow crops on farms for our community."
            ),
            GuideQuestion(
                id = "soc_1_q2",
                type = QuestionType.SHORT_QA,
                prompt = "Name three ways you can be a good helper in your neighborhood.",
                answer = "1. Put litter in dustbins. 2. Be polite to elders and neighbors. 3. Water plants and save electricity."
            )
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "soc_1_qz1",
                question = "Who designs buildings and houses?",
                options = listOf("Architect", "Chef", "Pilot", "Postman"),
                correctIndex = 0,
                explanation = "Architects draw plans and design buildings."
            ),
            QuizQuestion(
                id = "soc_1_qz2",
                question = "Where do we go when there is a fire emergency?",
                options = listOf("Post office", "Fire station", "Library", "Bakery"),
                correctIndex = 1,
                explanation = "Firefighters at the fire station respond to fires."
            )
        )
    ),
    Chapter(
        id = "soc_2",
        subjectId = SubjectId.SOCIAL,
        number = 2,
        title = "Maps, Directions & Our Earth",
        subtitle = "North, South, East, West, continents, and oceans",
        readMinutes = 4,
        summary = "Maps are flat drawings of places on Earth, while a Globe is a small round model of our planet. Knowing the four main directions helps us find our way anywhere!",
        keyConcepts = listOf(
            KeyConcept(
                title = "Four Cardinal Directions",
                explanation = "The four main directions are North (N), South (S), East (E), and West (W). The Sun always rises in the East and sets in the West.",
                example = "If you face the rising Sun (East), West is behind you, North is on your left, and South is on your right!"
            ),
            KeyConcept(
                title = "Continents & Oceans",
                explanation = "Earth has 7 huge land areas called Continents and 5 huge saltwater bodies called Oceans.",
                example = "Asia is the largest continent; the Pacific Ocean is the largest ocean."
            )
        ),
        rememberTip = "Remember 'Never Eat Soggy Waffles' clockwise starting at the top of a compass: North -> East -> South -> West!",
        referenceTitle = "Map Symbols & Earth Facts",
        referenceRows = listOf(
            "Top of a Map" to "Always points North",
            "Blue on a Map" to "Shows water (rivers, lakes, oceans)",
            "Green on a Map" to "Shows plains, parks, and forests",
            "Total Continents" to "7 Continents & 5 Oceans"
        ),
        guideQuestions = listOf(
            GuideQuestion(
                id = "soc_2_q1",
                type = QuestionType.SHORT_QA,
                prompt = "What is the difference between a map and a globe?",
                answer = "A globe is a round model of the whole Earth, while a map is a flat drawing of Earth or a smaller place like a city."
            ),
            GuideQuestion(
                id = "soc_2_q2",
                type = QuestionType.FILL_BLANK,
                prompt = "A tool with a magnetic needle used to find directions is called a _____ .",
                answer = "compass"
            )
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "soc_2_qz1",
                question = "In which direction does the Sun rise every morning?",
                options = listOf("North", "South", "East", "West"),
                correctIndex = 2,
                explanation = "The Sun always rises in the East and sets in the West."
            ),
            QuizQuestion(
                id = "soc_2_qz2",
                question = "Which is the largest continent on Earth?",
                options = listOf("Africa", "Europe", "Asia", "Australia"),
                correctIndex = 2,
                explanation = "Asia is the largest continent by both land and population."
            ),
            QuizQuestion(
                id = "soc_2_qz3",
                question = "Which color on a map usually stands for oceans and rivers?",
                options = listOf("Brown", "Blue", "Yellow", "Red"),
                correctIndex = 1,
                explanation = "Blue represents water bodies on maps."
            )
        )
    ),
    Chapter(
        id = "soc_3",
        subjectId = SubjectId.SOCIAL,
        number = 3,
        title = "Road Safety & Good Habits",
        subtitle = "Traffic lights, zebra crossings, and staying safe",
        readMinutes = 4,
        summary = "Safety rules protect us at home, in school, and on busy roads. Being alert and polite keeps both you and everyone around you safe.",
        keyConcepts = listOf(
            KeyConcept(
                title = "Traffic Light Rules",
                explanation = "Red means STOP. Yellow means WAIT / Get ready. Green means GO when the road is clear.",
                example = "Always cross the street on a black-and-white Zebra Crossing."
            ),
            KeyConcept(
                title = "Pedestrian Safety",
                explanation = "Walk on the footpath (sidewalk). Before crossing, look Right, look Left, and look Right again!",
                example = "Never play or run on a busy street."
            ),
            KeyConcept(
                title = "Safety at Home",
                explanation = "Never touch electric sockets with wet hands, stay away from sharp knives or hot stoves without an adult, and keep toys off stairs.",
                example = "Keep a small First-Aid kit handy for minor scrapes."
            )
        ),
        rememberTip = "Never stick your head or hands out of a moving school bus or car window!",
        referenceTitle = "Safety Checklist",
        referenceRows = listOf(
            "Red Light" to "Stop completely behind the white line",
            "Yellow Light" to "Slow down and wait safely",
            "Green Light" to "Go carefully",
            "Zebra Crossing" to "Safe stripes for walking across roads"
        ),
        guideQuestions = listOf(
            GuideQuestion(
                id = "soc_3_q1",
                type = QuestionType.SHORT_QA,
                prompt = "What should you check before crossing a road?",
                answer = "Look right, look left, and look right again, and only cross at a zebra crossing when vehicles have stopped."
            ),
            GuideQuestion(
                id = "soc_3_q2",
                type = QuestionType.TRUE_FALSE,
                prompt = "True or False: It is safe to touch a switchboard with wet hands.",
                answer = "False. Water conducts electricity and can give a dangerous shock."
            )
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "soc_3_qz1",
                question = "Where should pedestrians walk along a busy road?",
                options = listOf("Middle of the road", "Footpath / sidewalk", "Behind parked buses", "Cycle lane"),
                correctIndex = 1,
                explanation = "Footpaths keep walkers safely away from cars."
            ),
            QuizQuestion(
                id = "soc_3_qz2",
                question = "What does the YELLOW traffic light tell drivers?",
                options = listOf("Speed up", "Slow down and wait", "Turn left", "Honk horn"),
                correctIndex = 1,
                explanation = "Yellow warns drivers to slow down and prepare to stop."
            )
        )
    ),
    Chapter(
        id = "soc_4",
        subjectId = SubjectId.SOCIAL,
        number = 4,
        title = "Caring for Our Environment",
        subtitle = "Clean air, planting trees, and the 3 Rs",
        readMinutes = 4,
        summary = "Our environment includes the land, air, water, plants, and animals around us. Every child can be an Earth Protector by reducing waste and planting trees!",
        keyConcepts = listOf(
            KeyConcept(
                title = "The 3 Rs: Reduce, Reuse, Recycle",
                explanation = "Reduce means using less plastic. Reuse means using things again (like cloth bags). Recycle means turning old paper, glass, or cans into new things.",
                example = "Bring a reusable water bottle to school instead of throwaway plastic."
            ),
            KeyConcept(
                title = "Why Trees Matter",
                explanation = "Trees clean our air, give us oxygen, provide shade, hold soil in place, and give homes to birds and squirrels.",
                example = "Planting a sapling on your birthday helps the planet!"
            )
        ),
        rememberTip = "Separate wet kitchen waste (for compost) from dry waste (paper, plastic) in two bins!",
        referenceTitle = "Eco-Hero Habits",
        referenceRows = listOf(
            "Reduce" to "Turn off lights and fans when leaving a room",
            "Reuse" to "Use old jars for pencils and cloth bags for shopping",
            "Recycle" to "Put old newspapers and bottles in recycle bins"
        ),
        guideQuestions = listOf(
            GuideQuestion(
                id = "soc_4_q1",
                type = QuestionType.SHORT_QA,
                prompt = "What do the 3 Rs stand for?",
                answer = "Reduce, Reuse, and Recycle."
            ),
            GuideQuestion(
                id = "soc_4_q2",
                type = QuestionType.SHORT_QA,
                prompt = "Give two reasons why we should plant more trees.",
                answer = "1. Trees give us oxygen and clean air. 2. Trees provide fruits, shade, and homes for animals."
            )
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "soc_4_qz1",
                question = "Using an empty jam jar to store crayons is an example of:",
                options = listOf("Wasting", "Reusing", "Littering", "Polluting"),
                correctIndex = 1,
                explanation = "Giving an old item a new job is Reusing."
            ),
            QuizQuestion(
                id = "soc_4_qz2",
                question = "Which gas do green trees release that humans need to breathe?",
                options = listOf("Smoke", "Oxygen", "Nitrogen", "Helium"),
                correctIndex = 1,
                explanation = "Trees release oxygen during photosynthesis."
            )
        )
    )
)

val gkChapters = listOf(
    Chapter(
        id = "gk_1",
        subjectId = SubjectId.GK,
        number = 1,
        title = "Parts of a Computer",
        subtitle = "Input, processing, output, and storage devices",
        readMinutes = 4,
        summary = "A computer is an electronic machine that follows our instructions quickly and accurately. It works in three simple steps: Input -> Process -> Output!",
        keyConcepts = listOf(
            KeyConcept(
                title = "Input Devices",
                explanation = "Devices we use to enter words, clicks, or pictures into a computer.",
                example = "Keyboard (typing), Mouse (pointing/clicking), Microphone (voice)"
            ),
            KeyConcept(
                title = "The Brain: CPU",
                explanation = "CPU stands for Central Processing Unit. It thinks, calculates, and controls all parts of the computer.",
                example = "Just like your brain solves math sums, the CPU processes data."
            ),
            KeyConcept(
                title = "Output Devices",
                explanation = "Devices that show or play the result back to us.",
                example = "Monitor (screen), Printer (paper), Speakers (sound)"
            )
        ),
        rememberTip = "Always sit upright at a comfortable distance from the screen and rest your eyes every 20 minutes!",
        referenceTitle = "Computer Parts at a Glance",
        referenceRows = listOf(
            "CPU" to "Central Processing Unit — Brain of computer",
            "Keyboard & Mouse" to "Input devices",
            "Monitor & Printer" to "Output devices",
            "Hard Drive / USB" to "Storage devices"
        ),
        guideQuestions = listOf(
            GuideQuestion(
                id = "gk_1_q1",
                type = QuestionType.SHORT_QA,
                prompt = "What is the full form of CPU, and why is it called the brain of a computer?",
                answer = "CPU stands for Central Processing Unit. It is called the brain because it does all the thinking, calculating, and controlling."
            ),
            GuideQuestion(
                id = "gk_1_q2",
                type = QuestionType.FILL_BLANK,
                prompt = "A printout on paper is called a _____ copy, while text on a screen is a _____ copy.",
                answer = "hard copy, soft copy"
            )
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "gk_1_qz1",
                question = "Which part is called the brain of the computer?",
                options = listOf("Monitor", "Mouse", "CPU", "Printer"),
                correctIndex = 2,
                explanation = "The CPU processes every instruction."
            ),
            QuizQuestion(
                id = "gk_1_qz2",
                question = "Which one is an INPUT device?",
                options = listOf("Speakers", "Keyboard", "Printer", "Monitor"),
                correctIndex = 1,
                explanation = "A keyboard sends letters and numbers into the computer."
            )
        )
    ),
    Chapter(
        id = "gk_2",
        subjectId = SubjectId.GK,
        number = 2,
        title = "Our Solar System",
        subtitle = "The Sun, eight planets, and our Moon",
        readMinutes = 5,
        summary = "Far above the clouds lies our Solar System—a giant family led by the Sun! Eight planets travel around the Sun in paths called orbits.",
        keyConcepts = listOf(
            KeyConcept(
                title = "The Sun — Our Star",
                explanation = "The Sun is a huge ball of hot glowing gases at the center of our Solar System. It gives Earth light and warmth.",
                example = "Without the Sun, Earth would be dark and frozen."
            ),
            KeyConcept(
                title = "The Eight Planets",
                explanation = "In order from the Sun: Mercury, Venus, Earth, Mars, Jupiter, Saturn, Uranus, and Neptune.",
                example = "Jupiter is the largest planet; Saturn is famous for its bright icy rings!"
            ),
            KeyConcept(
                title = "Earth & Moon",
                explanation = "Earth is the third planet from the Sun and the only known planet with liquid water and life. The Moon is Earth's natural satellite.",
                example = "It takes Earth 365 days (1 year) to go around the Sun."
            )
        ),
        rememberTip = "Memory sentence for planet order: 'My Very Educated Mother Just Served Us Noodles' (Mercury, Venus, Earth, Mars, Jupiter, Saturn, Uranus, Neptune)!",
        referenceTitle = "Planet Records",
        referenceRows = listOf(
            "Closest to Sun" to "Mercury (smallest planet)",
            "Brightest / Hottest" to "Venus",
            "Red Planet" to "Mars",
            "Largest Planet" to "Jupiter"
        ),
        guideQuestions = listOf(
            GuideQuestion(
                id = "gk_2_q1",
                type = QuestionType.SHORT_QA,
                prompt = "Why is Mars called the Red Planet?",
                answer = "Mars looks reddish in the sky because its soil and rocks contain iron oxide (rust)."
            ),
            GuideQuestion(
                id = "gk_2_q2",
                type = QuestionType.FILL_BLANK,
                prompt = "The Earth takes _____ hours to spin once on its axis, which causes day and night.",
                answer = "24 hours"
            )
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "gk_2_qz1",
                question = "Which is the largest planet in our Solar System?",
                options = listOf("Earth", "Saturn", "Jupiter", "Neptune"),
                correctIndex = 2,
                explanation = "Jupiter is a giant gas planet—bigger than all others!"
            ),
            QuizQuestion(
                id = "gk_2_qz2",
                question = "Which planet is known for its dazzling rings?",
                options = listOf("Mercury", "Saturn", "Mars", "Venus"),
                correctIndex = 1,
                explanation = "Saturn has beautiful rings made of ice and rock."
            ),
            QuizQuestion(
                id = "gk_2_qz3",
                question = "Earth is which number planet from the Sun?",
                options = listOf("First", "Second", "Third", "Fourth"),
                correctIndex = 2,
                explanation = "Mercury (1), Venus (2), Earth (3)."
            )
        )
    ),
    Chapter(
        id = "gk_3",
        subjectId = SubjectId.GK,
        number = 3,
        title = "Amazing Animals & World Facts",
        subtitle = "Record-breaking wildlife, landmarks, and inventions",
        readMinutes = 4,
        summary = "Our planet is full of awesome record-holders—from the fastest cheetah on land to the giant blue whale in the sea, plus clever inventions that changed daily life!",
        keyConcepts = listOf(
            KeyConcept(
                title = "Animal Superlatives",
                explanation = "Blue Whale = largest animal ever. Cheetah = fastest land animal. Giraffe = tallest land animal. Ostrich = largest bird (cannot fly).",
                example = "The tiny Hummingbird can even fly backward!"
            ),
            KeyConcept(
                title = "Famous Inventions",
                explanation = "Wright Brothers invented the airplane; Alexander Graham Bell invented the telephone; Thomas Edison improved the electric light bulb.",
                example = "The wheel is one of the oldest and most helpful inventions ever."
            )
        ),
        rememberTip = "A group of lions is called a 'Pride', a group of fish is a 'School', and a group of bees is a 'Swarm'!",
        referenceTitle = "World Superlatives",
        referenceRows = listOf(
            "Largest Ocean" to "Pacific Ocean",
            "Highest Mountain" to "Mount Everest",
            "Fastest Land Animal" to "Cheetah",
            "Largest Animal" to "Blue Whale"
        ),
        guideQuestions = listOf(
            GuideQuestion(
                id = "gk_3_q1",
                type = QuestionType.SHORT_QA,
                prompt = "Who built and flew the first powered airplane?",
                answer = "The Wright Brothers (Orville and Wilbur Wright)."
            ),
            GuideQuestion(
                id = "gk_3_q2",
                type = QuestionType.FILL_BLANK,
                prompt = "The tallest land animal in the world is the _____ .",
                answer = "giraffe"
            )
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "gk_3_qz1",
                question = "Which is the largest animal on Earth?",
                options = listOf("African Elephant", "Blue Whale", "Giraffe", "Polar Bear"),
                correctIndex = 1,
                explanation = "The Blue Whale is the largest animal to live in the oceans."
            ),
            QuizQuestion(
                id = "gk_3_qz2",
                question = "Who invented the telephone?",
                options = listOf("Wright Brothers", "Alexander Graham Bell", "Isaac Newton", "Galileo"),
                correctIndex = 1,
                explanation = "Alexander Graham Bell invented the first practical telephone."
            ),
            QuizQuestion(
                id = "gk_3_qz3",
                question = "Which bird lays the largest egg and cannot fly?",
                options = listOf("Eagle", "Ostrich", "Owl", "Pigeon"),
                correctIndex = 1,
                explanation = "The Ostrich is the tallest, heaviest bird and runs fast instead of flying."
            )
        )
    ),
    Chapter(
        id = "gk_4",
        subjectId = SubjectId.GK,
        number = 4,
        title = "Healthy Digital & Life Skills",
        subtitle = "Smart screen habits, manners, and polite words",
        readMinutes = 3,
        summary = "Learning isn't only about textbooks—life skills like using polite words, staying safe online, and organizing your school bag help you shine every day!",
        keyConcepts = listOf(
            KeyConcept(
                title = "Five Magic Words",
                explanation = "'Please', 'Thank you', 'Sorry', 'Excuse me', and 'May I?' build friendship and kindness everywhere.",
                example = "Say 'Excuse me' before speaking when two adults are talking."
            ),
            KeyConcept(
                title = "Smart & Safe Screen Time",
                explanation = "Never share your full name, school name, address, or password online. Ask a parent or teacher before downloading any app.",
                example = "Balance screen time with outdoor play, drawing, and reading!"
            )
        ),
        rememberTip = "Pack your school bag the night before so your mornings feel calm and happy!",
        referenceTitle = "Daily Life Checklist",
        referenceRows = listOf(
            "Online Rule" to "Never share passwords or home address",
            "Politeness" to "Always say Please and Thank You",
            "Study Habit" to "Study 20 mins, then stretch and drink water"
        ),
        guideQuestions = listOf(
            GuideQuestion(
                id = "gk_4_q1",
                type = QuestionType.SHORT_QA,
                prompt = "What should you do if a stranger online asks for your photo or school name?",
                answer = "Do not reply or share any personal details, and tell your parents or teacher right away."
            ),
            GuideQuestion(
                id = "gk_4_q2",
                type = QuestionType.SHORT_QA,
                prompt = "Name four magic polite words you should use every day.",
                answer = "Please, Thank you, Sorry, and Excuse me."
            )
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "gk_4_qz1",
                question = "Should you ever share your password with online strangers?",
                options = listOf("Yes, if they ask nicely", "No, never!", "Only on weekends", "Only in games"),
                correctIndex = 1,
                explanation = "Keep passwords private—only share them with your parents."
            ),
            QuizQuestion(
                id = "gk_4_qz2",
                question = "Which phrase shows good manners when someone helps you?",
                options = listOf("Give me more", "Thank you!", "Go away", "Hurry up"),
                correctIndex = 1,
                explanation = "Saying 'Thank you!' shows gratitude."
            )
        )
    )
)
