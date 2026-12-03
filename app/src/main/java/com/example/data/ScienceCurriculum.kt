package com.example.data

import com.example.model.Chapter
import com.example.model.GuideQuestion
import com.example.model.KeyConcept
import com.example.model.QuestionType
import com.example.model.QuizQuestion
import com.example.model.SubjectId

val scienceChapters = listOf(
    Chapter(
        id = "sci_1",
        subjectId = SubjectId.SCIENCE,
        number = 1,
        title = "Living & Non-Living Things",
        subtitle = "How plants, animals, and objects around us differ",
        readMinutes = 4,
        summary = "Everything in our world belongs to one of two groups: Living things (which have life) and Non-living things (which do not). Living things breathe, grow, eat, feel, and reproduce!",
        keyConcepts = listOf(
            KeyConcept(
                title = "Signs of Life",
                explanation = "Living things need food, air, and water. They grow bigger over time, respond to changes, and produce young ones like themselves.",
                example = "A puppy grows into a dog; a seedling grows into a mango tree."
            ),
            KeyConcept(
                title = "Plants vs Animals",
                explanation = "Animals move from place to place to find food. Green plants stay rooted in one place and make their own food using sunlight!",
                example = "Sunflower turns toward the sun, even though its roots stay in the soil."
            ),
            KeyConcept(
                title = "Natural vs Human-Made Non-Living",
                explanation = "Rocks, clouds, and water are natural non-living things. Cars, chairs, and pencils are human-made non-living things.",
                example = "A toy robot moves with batteries, NOT because it is alive."
            )
        ),
        rememberTip = "Cars move and need fuel, but they are NON-LIVING because they do not grow, breathe, or have baby cars!",
        referenceTitle = "Living vs Non-Living Comparison",
        referenceRows = listOf(
            "Breathe & Grow" to "Living: Yes | Non-Living: No",
            "Need Food & Water" to "Living: Yes | Non-Living: No",
            "Reproduce Young" to "Living: Yes | Non-Living: No"
        ),
        guideQuestions = listOf(
            GuideQuestion(
                id = "sci_1_q1",
                type = QuestionType.SHORT_QA,
                prompt = "List any four features of living things.",
                answer = "Living things: (1) breathe air, (2) need food and water, (3) grow, and (4) reproduce young ones."
            ),
            GuideQuestion(
                id = "sci_1_q2",
                type = QuestionType.SHORT_QA,
                prompt = "How do plants breathe?",
                answer = "Plants breathe through tiny pores on the underside of their leaves called stomata."
            ),
            GuideQuestion(
                id = "sci_1_q3",
                type = QuestionType.TRUE_FALSE,
                prompt = "True or False: A cloud grows bigger in the sky, so it is a living thing.",
                answer = "False. Clouds do not eat, breathe, or reproduce."
            )
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "sci_1_qz1",
                question = "Which of these is a NATURAL non-living thing?",
                options = listOf("Plastic bottle", "River stone", "Bicycle", "Mango tree"),
                correctIndex = 1,
                explanation = "A river stone is found in nature and has no life."
            ),
            QuizQuestion(
                id = "sci_1_qz2",
                question = "Plants breathe through tiny openings called:",
                options = listOf("Gills", "Lungs", "Stomata", "Roots"),
                correctIndex = 2,
                explanation = "Stomata on leaves let air in and out."
            ),
            QuizQuestion(
                id = "sci_1_qz3",
                question = "Which one can make its own food using sunlight?",
                options = listOf("Rabbit", "Rose plant", "Mushroom", "Fish"),
                correctIndex = 1,
                explanation = "Green plants make food through photosynthesis."
            )
        )
    ),
    Chapter(
        id = "sci_2",
        subjectId = SubjectId.SCIENCE,
        number = 2,
        title = "Parts of a Plant",
        subtitle = "Roots, stems, leaves, flowers, and seeds",
        readMinutes = 5,
        summary = "Just like our body has organs with special jobs, a plant has two main systems: the Root System underground and the Shoot System above the ground.",
        keyConcepts = listOf(
            KeyConcept(
                title = "Roots (Anchor & Drink)",
                explanation = "Roots hold the plant firmly in the soil and absorb water and minerals.",
                example = "Taproot (carrot, radish) has one main thick root. Fibrous root (grass, rice) has many bushy roots."
            ),
            KeyConcept(
                title = "Stem (Highway)",
                explanation = "The stem holds the plant upright and carries water from the roots to the leaves, and food from leaves to the rest of the plant.",
                example = "Trees have thick woody stems called trunks."
            ),
            KeyConcept(
                title = "Leaves (The Food Factory)",
                explanation = "Leaves contain green chlorophyll and use sunlight, water, and carbon dioxide to make food—a process called Photosynthesis.",
                example = "Flowers grow into fruits, which protect the seeds inside!"
            )
        ),
        rememberTip = "Remember 'Chlorophyll' = the green magic pigment in leaves that catches sunlight to cook plant food!",
        referenceTitle = "Plant Part Jobs",
        referenceRows = listOf(
            "Root" to "Absorbs water & holds plant in soil",
            "Stem" to "Supports plant & carries water/food",
            "Leaf" to "Makes food (Photosynthesis)",
            "Flower & Seed" to "Makes fruit and grows new plants"
        ),
        guideQuestions = listOf(
            GuideQuestion(
                id = "sci_2_q1",
                type = QuestionType.SHORT_QA,
                prompt = "Why are leaves called the 'kitchen of the plant'?",
                answer = "Leaves are called the kitchen of the plant because they prepare food for the whole plant using sunlight, water, and air."
            ),
            GuideQuestion(
                id = "sci_2_q2",
                type = QuestionType.FILL_BLANK,
                prompt = "A seed needs water, air, and _____ to grow into a baby plant (germinate).",
                answer = "warmth (sunlight)"
            ),
            GuideQuestion(
                id = "sci_2_q3",
                type = QuestionType.SHORT_QA,
                prompt = "Name two roots that we eat as vegetables.",
                answer = "Carrot and radish (also beetroot or turnip)."
            )
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "sci_2_qz1",
                question = "Which part of the plant absorbs water from the soil?",
                options = listOf("Leaf", "Root", "Flower", "Seed"),
                correctIndex = 1,
                explanation = "Roots pull water and minerals from the soil."
            ),
            QuizQuestion(
                id = "sci_2_qz2",
                question = "What makes leaves look green?",
                options = listOf("Stomata", "Chlorophyll", "Pollen", "Nectar"),
                correctIndex = 1,
                explanation = "Chlorophyll is the green substance inside leaves."
            ),
            QuizQuestion(
                id = "sci_2_qz3",
                question = "Which plant has fibrous roots?",
                options = listOf("Carrot", "Grass", "Radish", "Bean"),
                correctIndex = 1,
                explanation = "Grasses have thin, bushy fibrous roots near the surface."
            )
        )
    ),
    Chapter(
        id = "sci_3",
        subjectId = SubjectId.SCIENCE,
        number = 3,
        title = "Animals & Their Feeding Habits",
        subtitle = "Herbivores, carnivores, omnivores, and food chains",
        readMinutes = 4,
        summary = "Animals eat different kinds of food, and their teeth and beaks match what they eat! Every living thing is connected through a Food Chain.",
        keyConcepts = listOf(
            KeyConcept(
                title = "Herbivores, Carnivores & Omnivores",
                explanation = "Herbivores eat only plants. Carnivores eat other animals. Omnivores eat both plants and animals.",
                example = "Cow (Herbivore) | Tiger (Carnivore) | Bear & Crow (Omnivores)"
            ),
            KeyConcept(
                title = "Teeth & Beaks",
                explanation = "Plant-eaters have flat grinding teeth. Meat-eaters have sharp tearing teeth. Rodents like squirrels have sharp front teeth for gnawing.",
                example = "Butterflies have a long tube to sip nectar; frogs use a sticky tongue."
            ),
            KeyConcept(
                title = "Food Chains",
                explanation = "A food chain shows who eats whom, and ALWAYS starts with a green plant!",
                example = "Grass -> Grasshopper -> Frog -> Snake -> Eagle"
            )
        ),
        rememberTip = "Every food chain begins with green plants because only plants can turn sunlight into food!",
        referenceTitle = "Animal Eating Groups",
        referenceRows = listOf(
            "Herbivore" to "Plant-eaters (Deer, Cow, Giraffe)",
            "Carnivore" to "Meat-eaters (Lion, Shark, Eagle)",
            "Omnivore" to "Eat both plants & meat (Bear, Human)"
        ),
        guideQuestions = listOf(
            GuideQuestion(
                id = "sci_3_q1",
                type = QuestionType.SHORT_QA,
                prompt = "Why do cows and goats chew the cud?",
                answer = "They swallow grass quickly at first, then bring it back to their mouth later to chew it thoroughly with flat back teeth."
            ),
            GuideQuestion(
                id = "sci_3_q2",
                type = QuestionType.SHORT_QA,
                prompt = "Write a simple 3-step food chain.",
                answer = "Carrot -> Rabbit -> Fox"
            ),
            GuideQuestion(
                id = "sci_3_q3",
                type = QuestionType.TRUE_FALSE,
                prompt = "True or False: Snakes chew their food into tiny pieces before swallowing.",
                answer = "False. Snakes swallow their prey whole."
            )
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "sci_3_qz1",
                question = "An animal that eats BOTH plants and animals is called an:",
                options = listOf("Herbivore", "Carnivore", "Omnivore", "Insectivore"),
                correctIndex = 2,
                explanation = "Omnivores eat both plant foods and meat."
            ),
            QuizQuestion(
                id = "sci_3_qz2",
                question = "Every food chain starts with:",
                options = listOf("A lion", "A green plant", "A worm", "A bird"),
                correctIndex = 1,
                explanation = "Green plants produce the first food energy from sunlight."
            ),
            QuizQuestion(
                id = "sci_3_qz3",
                question = "Which animal gnaws on hard nuts and seeds?",
                options = listOf("Lion", "Squirrel", "Frog", "Cow"),
                correctIndex = 1,
                explanation = "Squirrels have sharp front teeth for gnawing."
            )
        )
    ),
    Chapter(
        id = "sci_4",
        subjectId = SubjectId.SCIENCE,
        number = 4,
        title = "Food, Health & Our Body",
        subtitle = "Balanced diet, food groups, and staying strong",
        readMinutes = 4,
        summary = "Food gives us energy to play, helps our body grow, and protects us from sickness. Eating the right mix of foods every day is called a Balanced Diet.",
        keyConcepts = listOf(
            KeyConcept(
                title = "Three Main Food Groups",
                explanation = "Energy-giving foods (rice, bread, potato), Body-building foods (milk, eggs, beans, fish), and Protective foods (fruits & vegetables).",
                example = "A healthy lunch has rice + lentils + spinach + fruit!"
            ),
            KeyConcept(
                title = "Water & Roughage",
                explanation = "Drinking 6–8 glasses of clean water daily keeps our blood flowing and digestion smooth. Fiber (roughage) in veggies cleans our tummy.",
                example = "Whole apples and carrots are rich in healthy fiber."
            ),
            KeyConcept(
                title = "Good Hygiene Habits",
                explanation = "Wash hands with soap before meals, brush teeth twice a day, and keep food covered from flies and dust.",
                example = "Fresh home-cooked meals are healthier than sugary junk food."
            )
        ),
        rememberTip = "Eat a 'rainbow' of fruits and vegetables—different colors give different vitamins to protect your eyes, skin, and bones!",
        referenceTitle = "Food Power Guide",
        referenceRows = listOf(
            "Energy Foods" to "Rice, wheat, oats, potatoes",
            "Body-Building" to "Milk, pulses (dal), eggs, fish",
            "Protective Foods" to "Oranges, spinach, carrots, berries"
        ),
        guideQuestions = listOf(
            GuideQuestion(
                id = "sci_4_q1",
                type = QuestionType.SHORT_QA,
                prompt = "What is a balanced diet?",
                answer = "A balanced diet is a meal plan that includes all nutrients—energy-giving, body-building, and protective foods—plus water in the right amounts."
            ),
            GuideQuestion(
                id = "sci_4_q2",
                type = QuestionType.FILL_BLANK,
                prompt = "Milk and eggs are rich in protein, so they are called _____ foods.",
                answer = "body-building"
            ),
            GuideQuestion(
                id = "sci_4_q3",
                type = QuestionType.TRUE_FALSE,
                prompt = "True or False: Washing hands before eating helps stop germs from entering our body.",
                answer = "True."
            )
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "sci_4_qz1",
                question = "Which food helps build strong muscles and bones?",
                options = listOf("Soda", "Milk and eggs", "Candy", "Chips"),
                correctIndex = 1,
                explanation = "Milk and eggs are body-building foods rich in protein and calcium."
            ),
            QuizQuestion(
                id = "sci_4_qz2",
                question = "Fruits and vegetables are called:",
                options = listOf("Protective foods", "Junk foods", "Fuel foods", "Dry foods"),
                correctIndex = 0,
                explanation = "Vitamins and minerals in fruits and veggies protect us from illness."
            ),
            QuizQuestion(
                id = "sci_4_qz3",
                question = "How many times should we brush our teeth every day?",
                options = listOf("Once a week", "Twice a day", "Once a month", "Only on Sundays"),
                correctIndex = 1,
                explanation = "Brushing morning and night keeps teeth free of cavities."
            )
        )
    ),
    Chapter(
        id = "sci_5",
        subjectId = SubjectId.SCIENCE,
        number = 5,
        title = "Water, Air & Weather",
        subtitle = "States of water, the water cycle, and seasons",
        readMinutes = 5,
        summary = "Air and water are Earth's most precious gifts. Water can change between solid ice, liquid water, and invisible water vapor—creating clouds and rain in the Water Cycle!",
        keyConcepts = listOf(
            KeyConcept(
                title = "Three Forms of Water",
                explanation = "Ice is solid water. Tap water is liquid. Steam/vapor is water as a gas. Heating turns liquid to gas (Evaporation); cooling turns gas back to liquid (Condensation).",
                example = "Wet clothes dry in the sun because water evaporates into the air."
            ),
            KeyConcept(
                title = "The Water Cycle",
                explanation = "Sun heats river/sea water -> vapor rises -> cools into clouds -> falls as rain or snow -> flows back to rivers and seas!",
                example = "Rainwater fills ponds, wells, and rivers again."
            ),
            KeyConcept(
                title = "Air & Weather",
                explanation = "Moving air is called wind. A gentle wind is a breeze; a strong wind is a gale or storm. Weather changes day to day (sunny, rainy, windy, cloudy).",
                example = "Never waste water—turn off the tap while brushing!"
            )
        ),
        rememberTip = "Evaporation = water going UP as vapor. Condensation = vapor cooling DOWN into water drops!",
        referenceTitle = "Water Changes",
        referenceRows = listOf(
            "Melting" to "Solid ice -> Liquid water (by heating)",
            "Freezing" to "Liquid water -> Solid ice (by cooling)",
            "Evaporation" to "Liquid water -> Water vapor (by sun/heat)",
            "Condensation" to "Water vapor -> Liquid drops (forming clouds)"
        ),
        guideQuestions = listOf(
            GuideQuestion(
                id = "sci_5_q1",
                type = QuestionType.SHORT_QA,
                prompt = "Why do water droplets form on the outside of an ice-cold glass?",
                answer = "Water vapor in the warm air touches the cold glass, cools down, and condenses into tiny liquid water drops."
            ),
            GuideQuestion(
                id = "sci_5_q2",
                type = QuestionType.SHORT_QA,
                prompt = "Write two ways we can save water at home.",
                answer = "1. Turn off taps tightly after washing hands.\n2. Use a bucket instead of a hose to water plants or wash a bike."
            ),
            GuideQuestion(
                id = "sci_5_q3",
                type = QuestionType.FILL_BLANK,
                prompt = "A gentle, pleasant wind is called a _____ .",
                answer = "breeze"
            )
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "sci_5_qz1",
                question = "What turns river water into water vapor in nature?",
                options = listOf("Moonlight", "Heat of the Sun", "Tree roots", "Fish"),
                correctIndex = 1,
                explanation = "The Sun warms water so it evaporates into the sky."
            ),
            QuizQuestion(
                id = "sci_5_qz2",
                question = "Which is the SOLID form of water?",
                options = listOf("Rain", "Steam", "Ice", "Dew"),
                correctIndex = 2,
                explanation = "Ice is frozen solid water."
            ),
            QuizQuestion(
                id = "sci_5_qz3",
                question = "What is moving air called?",
                options = listOf("Fog", "Wind", "Frost", "Shade"),
                correctIndex = 1,
                explanation = "Air in motion is called wind."
            )
        )
    )
)
