package com.example.data

import com.example.model.Chapter
import com.example.model.GuideQuestion
import com.example.model.KeyConcept
import com.example.model.QuestionType
import com.example.model.QuizQuestion
import com.example.model.SubjectId

val englishChapters = listOf(
    Chapter(
        id = "eng_1",
        subjectId = SubjectId.ENGLISH,
        number = 1,
        title = "Nouns, Pronouns & Adjectives",
        subtitle = "Naming words, replacing words, and describing words",
        readMinutes = 4,
        summary = "Every sentence we speak or write uses building blocks called Parts of Speech. In Class 3, mastering Nouns (naming words), Pronouns (words that replace nouns), and Adjectives (describing words) helps you write clear and colorful sentences.",
        keyConcepts = listOf(
            KeyConcept(
                title = "Common & Proper Nouns",
                explanation = "A Common Noun names any general person, place, or thing. A Proper Noun names a specific one and ALWAYS starts with a capital letter.",
                example = "Common: city, boy, river | Proper: Dhaka, Aarav, Amazon"
            ),
            KeyConcept(
                title = "Pronouns",
                explanation = "Pronouns take the place of nouns so we do not repeat the same name again and again.",
                example = "He, she, it, we, they, you (e.g., 'Maya is kind. She helps everyone.')"
            ),
            KeyConcept(
                title = "Adjectives",
                explanation = "Adjectives describe a noun or pronoun by telling us its color, size, shape, or number.",
                example = "Three red apples, a tall giraffe, a soft pillow"
            )
        ),
        rememberTip = "Always capitalize Proper Nouns like days of the week (Monday), months (March), and people's names—even in the middle of a sentence!",
        referenceTitle = "Quick Grammar Chart",
        referenceRows = listOf(
            "Noun" to "Names a person, place, animal, or thing (book, school)",
            "Pronoun" to "Replaces a noun (he, she, it, they, we)",
            "Adjective" to "Describes a noun (happy, blue, five, tiny)"
        ),
        guideQuestions = listOf(
            GuideQuestion(
                id = "eng_1_q1",
                type = QuestionType.SHORT_QA,
                prompt = "What is the difference between a common noun and a proper noun? Give one example of each.",
                answer = "A common noun is a general name (e.g., 'school'), while a proper noun is a special name for a specific person, place, or thing and starts with a capital letter (e.g., 'Greenwood School')."
            ),
            GuideQuestion(
                id = "eng_1_q2",
                type = QuestionType.FILL_BLANK,
                prompt = "Rohan forgot his lunchbox, so I shared mine with _____ . (he / him)",
                answer = "him",
                tip = "Use 'him' after words like 'with', 'to', or 'for'."
            ),
            GuideQuestion(
                id = "eng_1_q3",
                type = QuestionType.SHORT_QA,
                prompt = "Underline the adjectives in this sentence: 'The fluffy white rabbit ate two crunchy carrots.'",
                answer = "fluffy, white, two, crunchy"
            ),
            GuideQuestion(
                id = "eng_1_q4",
                type = QuestionType.TRUE_FALSE,
                prompt = "True or False: The word 'Sunday' is a common noun.",
                answer = "False. 'Sunday' is a proper noun because it names a specific day of the week."
            )
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "eng_1_qz1",
                question = "Which word is a Proper Noun?",
                options = listOf("mountain", "river", "Mount Everest", "garden"),
                correctIndex = 2,
                explanation = "'Mount Everest' names a specific mountain and starts with capital letters."
            ),
            QuizQuestion(
                id = "eng_1_qz2",
                question = "Choose the best pronoun: 'Sara and I love drawing. _____ draw every evening.'",
                options = listOf("They", "We", "She", "It"),
                correctIndex = 1,
                explanation = "'Sara and I' includes the speaker, so 'We' is the right pronoun."
            ),
            QuizQuestion(
                id = "eng_1_qz3",
                question = "Which word is an Adjective in 'The clever fox jumped'?",
                options = listOf("The", "clever", "fox", "jumped"),
                correctIndex = 1,
                explanation = "'clever' describes the noun 'fox'."
            ),
            QuizQuestion(
                id = "eng_1_qz4",
                question = "Which sentence uses capital letters correctly?",
                options = listOf(
                    "we went to the park on friday.",
                    "We went to the Park on friday.",
                    "We went to the park on Friday.",
                    "we went to the park on Friday."
                ),
                correctIndex = 2,
                explanation = "Sentences begin with a capital letter and days like 'Friday' are capitalized."
            )
        )
    ),
    Chapter(
        id = "eng_2",
        subjectId = SubjectId.ENGLISH,
        number = 2,
        title = "Verbs & Simple Tenses",
        subtitle = "Action words in past, present, and future",
        readMinutes = 5,
        summary = "Verbs are action words that tell us what someone or something does. By changing the verb form, we can show whether an action happens right now (Present), already happened (Past), or will happen later (Future).",
        keyConcepts = listOf(
            KeyConcept(
                title = "Action & Helping Verbs",
                explanation = "Action verbs show movement or activity (run, read, write). Helping verbs like 'is', 'am', 'are', 'was', and 'were' link the subject to the rest of the sentence.",
                example = "The birds fly. / The birds are happy."
            ),
            KeyConcept(
                title = "Simple Present & Past Tense",
                explanation = "Present tense describes daily habits or facts. Past tense describes finished actions, often made by adding '-ed' or using irregular forms.",
                example = "Walk -> Walked | Play -> Played | Go -> Went | Eat -> Ate"
            ),
            KeyConcept(
                title = "Simple Future Tense",
                explanation = "Add 'will' before the base verb to talk about actions that will happen tomorrow or later.",
                example = "I will visit my grandmother next week."
            )
        ),
        rememberTip = "Watch out for irregular past verbs! We say 'went' (not 'goed'), 'wrote' (not 'writed'), and 'saw' (not 'seed').",
        referenceTitle = "Common Irregular Verbs",
        referenceRows = listOf(
            "Go" to "Went (Past) | Will go (Future)",
            "See" to "Saw (Past) | Will see (Future)",
            "Write" to "Wrote (Past) | Will write (Future)",
            "Eat" to "Ate (Past) | Will eat (Future)"
        ),
        guideQuestions = listOf(
            GuideQuestion(
                id = "eng_2_q1",
                type = QuestionType.FILL_BLANK,
                prompt = "Yesterday, Mina _____ a colorful butterfly in the garden. (see / saw)",
                answer = "saw",
                tip = "'Yesterday' tells us the action happened in the past."
            ),
            GuideQuestion(
                id = "eng_2_q2",
                type = QuestionType.SHORT_QA,
                prompt = "Rewrite this sentence in the Future Tense: 'Tariq plays football.'",
                answer = "Tariq will play football."
            ),
            GuideQuestion(
                id = "eng_2_q3",
                type = QuestionType.FILL_BLANK,
                prompt = "The puppies _____ sleeping in the basket right now. (is / are)",
                answer = "are",
                tip = "'Puppies' is plural (more than one), so we use 'are'."
            ),
            GuideQuestion(
                id = "eng_2_q4",
                type = QuestionType.TRUE_FALSE,
                prompt = "True or False: In 'She runs fast', the verb is 'fast'.",
                answer = "False. 'runs' is the action verb; 'fast' describes how she runs."
            )
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "eng_2_qz1",
                question = "What is the past tense of 'write'?",
                options = listOf("writed", "wrote", "writing", "writes"),
                correctIndex = 1,
                explanation = "'Write' is an irregular verb; its past tense is 'wrote'."
            ),
            QuizQuestion(
                id = "eng_2_qz2",
                question = "Which sentence is in the Simple Future tense?",
                options = listOf(
                    "He painted a house.",
                    "He paints a house.",
                    "He will paint a house.",
                    "He is painting a house."
                ),
                correctIndex = 2,
                explanation = "Using 'will' + base verb shows future tense."
            ),
            QuizQuestion(
                id = "eng_2_qz3",
                question = "Pick the right helping verb: 'I _____ ready for school.'",
                options = listOf("is", "are", "am", "were"),
                correctIndex = 2,
                explanation = "Always use 'am' with the pronoun 'I' in the present tense."
            ),
            QuizQuestion(
                id = "eng_2_qz4",
                question = "Which word is an action verb?",
                options = listOf("bright", "skip", "table", "blue"),
                correctIndex = 1,
                explanation = "'skip' is something you can do—an action!"
            )
        )
    ),
    Chapter(
        id = "eng_3",
        subjectId = SubjectId.ENGLISH,
        number = 3,
        title = "Sentences & Punctuation",
        subtitle = "Capital letters, full stops, question marks, and exclamations",
        readMinutes = 4,
        summary = "A sentence is a group of words that makes complete sense. Punctuation marks act like traffic signals in reading—they tell us when to pause, when a question is asked, and when a sentence ends.",
        keyConcepts = listOf(
            KeyConcept(
                title = "Types of Sentences",
                explanation = "A Statement tells something and ends with a full stop (.). A Question asks something and ends with a question mark (?). An Exclamation shows strong feeling and ends with (!).",
                example = "Statement: The sky is blue. | Question: Where is my pen? | Exclamation: What a lovely rainbow!"
            ),
            KeyConcept(
                title = "Using Commas in Lists",
                explanation = "Use a comma (,) to separate three or more items in a list so the sentence is easy to read.",
                example = "I packed pencils, erasers, rulers, and crayons."
            ),
            KeyConcept(
                title = "Apostrophe for Contractions",
                explanation = "An apostrophe (') shows where letters are left out when two words join together.",
                example = "do not -> don't | I am -> I'm | cannot -> can't"
            )
        ),
        rememberTip = "Every complete sentence must have two things: a naming part (Subject) and a telling part (Predicate/Verb).",
        referenceTitle = "Punctuation Toolkit",
        referenceRows = listOf(
            "." to "Full Stop — ends a telling sentence",
            "?" to "Question Mark — ends an asking sentence",
            "!" to "Exclamation Mark — shows surprise or excitement",
            "," to "Comma — separates items in a list"
        ),
        guideQuestions = listOf(
            GuideQuestion(
                id = "eng_3_q1",
                type = QuestionType.SHORT_QA,
                prompt = "Punctuate this sentence correctly: 'did you bring apples bananas and grapes'",
                answer = "Did you bring apples, bananas, and grapes?"
            ),
            GuideQuestion(
                id = "eng_3_q2",
                type = QuestionType.SHORT_QA,
                prompt = "Write the short form (contraction) for: (a) 'do not' and (b) 'she is'.",
                answer = "(a) don't   (b) she's"
            ),
            GuideQuestion(
                id = "eng_3_q3",
                type = QuestionType.TRUE_FALSE,
                prompt = "True or False: 'Under the big mango tree' is a complete sentence.",
                answer = "False. It does not tell us who or what is doing something."
            )
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "eng_3_qz1",
                question = "Which mark goes at the end of 'What time does the bus arrive'?",
                options = listOf(".", "?", "!", ","),
                correctIndex = 1,
                explanation = "It asks a question, so it needs a question mark (?)."
            ),
            QuizQuestion(
                id = "eng_3_qz2",
                question = "What does 'can't' stand for?",
                options = listOf("can it", "cannot", "can to", "could not"),
                correctIndex = 1,
                explanation = "'can't' is the contraction of 'cannot'."
            ),
            QuizQuestion(
                id = "eng_3_qz3",
                question = "Which group of words is a complete sentence?",
                options = listOf(
                    "Running very fast.",
                    "In the tall grass.",
                    "The lion roared loudly.",
                    "Red and yellow flowers."
                ),
                correctIndex = 2,
                explanation = "'The lion roared loudly.' has a subject and an action and makes complete sense."
            )
        )
    ),
    Chapter(
        id = "eng_4",
        subjectId = SubjectId.ENGLISH,
        number = 4,
        title = "Vocabulary: Synonyms & Antonyms",
        subtitle = "Words with same meanings, opposite meanings, and plurals",
        readMinutes = 4,
        summary = "Growing your vocabulary makes both reading and writing much easier! Synonyms are words with similar meanings, Antonyms are opposites, and Plurals help us talk about more than one thing.",
        keyConcepts = listOf(
            KeyConcept(
                title = "Synonyms (Same Meaning)",
                explanation = "Words that mean almost the same thing.",
                example = "happy = joyful | big = huge | fast = quick | start = begin"
            ),
            KeyConcept(
                title = "Antonyms (Opposite Meaning)",
                explanation = "Words that have completely opposite meanings.",
                example = "hot / cold | brave / timid | empty / full | early / late"
            ),
            KeyConcept(
                title = "Singular & Plural Rules",
                explanation = "Most nouns add '-s', nouns ending in s/sh/ch/x add '-es', and nouns ending in consonant + y change 'y' to '-ies'.",
                example = "cat -> cats | box -> boxes | baby -> babies | child -> children"
            )
        ),
        rememberTip = "When a word ends in a vowel + 'y' (like 'boy' or 'key'), just add '-s' (boys, keys)—do NOT change the 'y'!",
        referenceTitle = "Handy Word Pairs",
        referenceRows = listOf(
            "Synonyms" to "Brave = Courageous | Quiet = Silent",
            "Antonyms" to "Ancient <> Modern | Bright <> Dim",
            "Irregular Plurals" to "Tooth -> Teeth | Mouse -> Mice | Foot -> Feet"
        ),
        guideQuestions = listOf(
            GuideQuestion(
                id = "eng_4_q1",
                type = QuestionType.SHORT_QA,
                prompt = "Write the plural of: (a) brush  (b) city  (c) leaf",
                answer = "(a) brushes  (b) cities  (c) leaves"
            ),
            GuideQuestion(
                id = "eng_4_q2",
                type = QuestionType.FILL_BLANK,
                prompt = "Write an antonym for 'polite': _____",
                answer = "rude (or impolite)"
            ),
            GuideQuestion(
                id = "eng_4_q3",
                type = QuestionType.FILL_BLANK,
                prompt = "Write a synonym for 'tiny': _____",
                answer = "small (or little, miniature)"
            )
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "eng_4_qz1",
                question = "Which word is an antonym of 'ancient'?",
                options = listOf("old", "modern", "dusty", "stone"),
                correctIndex = 1,
                explanation = "'Ancient' means very old, so its opposite is 'modern'."
            ),
            QuizQuestion(
                id = "eng_4_qz2",
                question = "What is the correct plural of 'story'?",
                options = listOf("storys", "storyes", "stories", "storis"),
                correctIndex = 2,
                explanation = "'story' ends in consonant + y, so drop 'y' and add '-ies'."
            ),
            QuizQuestion(
                id = "eng_4_qz3",
                question = "Which pair are synonyms?",
                options = listOf("tall / short", "smart / clever", "open / shut", "day / night"),
                correctIndex = 1,
                explanation = "'smart' and 'clever' have similar meanings."
            )
        )
    ),
    Chapter(
        id = "eng_5",
        subjectId = SubjectId.ENGLISH,
        number = 5,
        title = "Reading & Paragraph Writing",
        subtitle = "Understanding stories and writing neat short paragraphs",
        readMinutes = 5,
        summary = "Good readers look for the main idea and supporting details in every story. Good writers organize their thoughts into a neat paragraph with a topic sentence, supporting sentences, and a closing sentence.",
        keyConcepts = listOf(
            KeyConcept(
                title = "Story Elements",
                explanation = "Every story has Characters (who), a Setting (where and when), and a Plot (what happens at the beginning, middle, and end).",
                example = "In 'The Thirsty Crow', the crow is the character and a hot dry garden is the setting."
            ),
            KeyConcept(
                title = "The Hamburger Paragraph",
                explanation = "Top bun = Topic Sentence (main idea). Filling = 2–3 Detail Sentences. Bottom bun = Closing Sentence (wrap-up).",
                example = "Topic: 'My favorite season is winter.' Details: 'The air is cool...' Closing: 'I always enjoy winter days.'"
            ),
            KeyConcept(
                title = "Prepositions of Place",
                explanation = "Words like 'in', 'on', 'under', 'behind', and 'between' tell where something is located.",
                example = "The cat is sleeping under the wooden chair."
            )
        ),
        rememberTip = "When answering a comprehension question, always check the passage again for exact clues instead of guessing!",
        referenceTitle = "Paragraph Checklist",
        referenceRows = listOf(
            "1. Topic" to "Tell the reader what the paragraph is about",
            "2. Details" to "Give 2 or 3 clear facts or examples",
            "3. Closing" to "End with your final feeling or summary",
            "4. Check" to "Check spelling, capitals, and full stops"
        ),
        guideQuestions = listOf(
            GuideQuestion(
                id = "eng_5_q1",
                type = QuestionType.SHORT_QA,
                prompt = "Read: 'Ritu planted a mango seed in a pot. She watered it every morning. Soon, two green leaves popped out.' — Why did the seed grow?",
                answer = "The seed grew because Ritu planted it in a pot and watered it every morning."
            ),
            GuideQuestion(
                id = "eng_5_q2",
                type = QuestionType.FILL_BLANK,
                prompt = "The school bag is lying _____ the table and the chair. (between / in)",
                answer = "between"
            ),
            GuideQuestion(
                id = "eng_5_q3",
                type = QuestionType.SHORT_QA,
                prompt = "Write a 3-sentence paragraph on 'My Best Friend'.",
                answer = "My best friend is Kabir. We sit together in Class 3 and share our storybooks at recess. He is always kind and makes everyone smile."
            )
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "eng_5_qz1",
                question = "What tells you WHERE and WHEN a story happens?",
                options = listOf("Character", "Setting", "Title", "Verb"),
                correctIndex = 1,
                explanation = "The Setting describes the time and place of a story."
            ),
            QuizQuestion(
                id = "eng_5_qz2",
                question = "Which word is a preposition?",
                options = listOf("quickly", "under", "jumped", "apple"),
                correctIndex = 1,
                explanation = "'under' shows position/place, so it is a preposition."
            ),
            QuizQuestion(
                id = "eng_5_qz3",
                question = "What should the first sentence of a paragraph do?",
                options = listOf(
                    "Say goodbye",
                    "Introduce the main idea",
                    "List random words",
                    "Ask a riddle"
                ),
                correctIndex = 1,
                explanation = "The topic sentence introduces the main idea of the paragraph."
            )
        )
    )
)
