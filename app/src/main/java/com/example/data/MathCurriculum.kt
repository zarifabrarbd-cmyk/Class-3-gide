package com.example.data

import com.example.model.Chapter
import com.example.model.GuideQuestion
import com.example.model.KeyConcept
import com.example.model.QuestionType
import com.example.model.QuizQuestion
import com.example.model.SubjectId

val mathChapters = listOf(
    Chapter(
        id = "math_1",
        subjectId = SubjectId.MATH,
        number = 1,
        title = "4-Digit Numbers & Place Value",
        subtitle = "Thousands, hundreds, tens, ones, and comparing numbers",
        readMinutes = 5,
        summary = "In Class 3, we step beyond 999 into 4-digit numbers up to 9,999! Understanding Place Value helps us read large numbers, write them in expanded form, and compare which number is greater or smaller.",
        keyConcepts = listOf(
            KeyConcept(
                title = "Place Value Houses",
                explanation = "A 4-digit number has four places from right to left: Ones (O), Tens (T), Hundreds (H), and Thousands (Th).",
                example = "In 4,582: 4 is Thousands (4,000), 5 is Hundreds (500), 8 is Tens (80), 2 is Ones (2)."
            ),
            KeyConcept(
                title = "Expanded Form",
                explanation = "Writing a number as the sum of the value of each digit.",
                example = "3,609 = 3,000 + 600 + 0 + 9"
            ),
            KeyConcept(
                title = "Even & Odd Numbers",
                explanation = "Numbers ending in 0, 2, 4, 6, or 8 are Even. Numbers ending in 1, 3, 5, 7, or 9 are Odd.",
                example = "1,246 is Even | 3,579 is Odd"
            )
        ),
        rememberTip = "To compare two 4-digit numbers, always start from the LEFT (Thousands place), not the Ones place!",
        referenceTitle = "Place Value Chart (Example: 7,345)",
        referenceRows = listOf(
            "Thousands (Th)" to "7 -> Value = 7,000",
            "Hundreds (H)" to "3 -> Value = 300",
            "Tens (T)" to "4 -> Value = 40",
            "Ones (O)" to "5 -> Value = 5"
        ),
        guideQuestions = listOf(
            GuideQuestion(
                id = "math_1_q1",
                type = QuestionType.SHORT_QA,
                prompt = "Write 6,408 in words and in expanded form.",
                answer = "Words: Six thousand four hundred eight.\nExpanded: 6,000 + 400 + 8"
            ),
            GuideQuestion(
                id = "math_1_q2",
                type = QuestionType.FILL_BLANK,
                prompt = "What is the place value of 7 in 5,729?",
                answer = "700 (7 Hundreds)"
            ),
            GuideQuestion(
                id = "math_1_q3",
                type = QuestionType.WORD_PROBLEM,
                prompt = "Make the largest and smallest 4-digit numbers using the digits 3, 8, 0, 5 once each.",
                answer = "Largest: 8,530   |   Smallest: 3,058",
                tip = "A 4-digit number cannot start with 0, so put 3 first and 0 second for the smallest!"
            ),
            GuideQuestion(
                id = "math_1_q4",
                type = QuestionType.TRUE_FALSE,
                prompt = "True or False: 1,000 is the smallest 4-digit number.",
                answer = "True. Before 1,000 comes 999, which has 3 digits."
            )
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "math_1_qz1",
                question = "Which number equals 5,000 + 300 + 20 + 4?",
                options = listOf("5,342", "5,324", "5,234", "3,524"),
                correctIndex = 1,
                explanation = "5 Thousands, 3 Hundreds, 2 Tens, and 4 Ones make 5,324."
            ),
            QuizQuestion(
                id = "math_1_qz2",
                question = "Which number is the greatest?",
                options = listOf("4,899", "4,989", "4,998", "4,898"),
                correctIndex = 2,
                explanation = "Compare Tens after 4,9__: 98 vs 89, so 4,998 is greatest."
            ),
            QuizQuestion(
                id = "math_1_qz3",
                question = "Which of these is an EVEN number?",
                options = listOf("2,341", "6,785", "4,190", "9,007"),
                correctIndex = 2,
                explanation = "4,190 ends in 0, which makes it an even number."
            ),
            QuizQuestion(
                id = "math_1_qz4",
                question = "What comes just before 3,000?",
                options = listOf("2,990", "2,999", "3,001", "2,900"),
                correctIndex = 1,
                explanation = "3,000 - 1 = 2,999."
            )
        )
    ),
    Chapter(
        id = "math_2",
        subjectId = SubjectId.MATH,
        number = 2,
        title = "Addition & Subtraction",
        subtitle = "Adding with carrying, subtracting with borrowing, and word problems",
        readMinutes = 5,
        summary = "Addition puts amounts together, while Subtraction finds how many are left or what the difference is. Always line up Ones under Ones, Tens under Tens, and Hundreds under Hundreds!",
        keyConcepts = listOf(
            KeyConcept(
                title = "Addition with Regrouping (Carrying)",
                explanation = "When digits in a column add up to 10 or more, write the ones digit below and carry the tens digit to the next column on the left.",
                example = "278 + 145: 8+5=13 (write 3, carry 1); 7+4+1=12 (write 2, carry 1); 2+1+1=4 -> 423"
            ),
            KeyConcept(
                title = "Subtraction with Borrowing",
                explanation = "If the top digit is smaller than the bottom digit, borrow 1 ten (equal to 10) from the neighbor on the left.",
                example = "504 - 238 = 266"
            ),
            KeyConcept(
                title = "Clue Words in Story Problems",
                explanation = "'Total', 'altogether', 'sum', 'more' usually mean Add. 'Left', 'remaining', 'difference', 'less' usually mean Subtract.",
                example = "If a library has 450 books and lends 125, 'left' tells us to subtract: 450 - 125 = 325."
            )
        ),
        rememberTip = "Check your subtraction answer by adding! If Answer + Subtrahend = Top Number, your work is 100% correct.",
        referenceTitle = "Mental Math Shortcuts",
        referenceRows = listOf(
            "Add 9" to "Add 10, then subtract 1 (e.g., 46 + 9 = 56 - 1 = 55)",
            "Add 0" to "Number stays the same (385 + 0 = 385)",
            "Subtract itself" to "Always equals 0 (742 - 742 = 0)"
        ),
        guideQuestions = listOf(
            GuideQuestion(
                id = "math_2_q1",
                type = QuestionType.WORD_PROBLEM,
                prompt = "A fruit seller sold 348 apples on Monday and 275 apples on Tuesday. How many apples did he sell in total?",
                answer = "Step 1: Apples on Monday = 348\nStep 2: Apples on Tuesday = 275\nStep 3: Total = 348 + 275 = 623 apples."
            ),
            GuideQuestion(
                id = "math_2_q2",
                type = QuestionType.WORD_PROBLEM,
                prompt = "There are 600 students in a school. 284 students went on a picnic. How many students stayed in school?",
                answer = "Step 1: Total students = 600\nStep 2: Students on picnic = 284\nStep 3: Remaining = 600 - 284 = 316 students."
            ),
            GuideQuestion(
                id = "math_2_q3",
                type = QuestionType.FILL_BLANK,
                prompt = "450 + _____ = 700",
                answer = "250 (because 700 - 450 = 250)"
            )
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "math_2_qz1",
                question = "What is 467 + 258?",
                options = listOf("615", "715", "725", "625"),
                correctIndex = 2,
                explanation = "7+8=15 (5, carry 1); 6+5+1=12 (2, carry 1); 4+2+1=7 -> 725."
            ),
            QuizQuestion(
                id = "math_2_qz2",
                question = "What is 500 - 165?",
                options = listOf("345", "335", "435", "365"),
                correctIndex = 1,
                explanation = "335 + 165 = 500."
            ),
            QuizQuestion(
                id = "math_2_qz3",
                question = "Nadia has 84 stickers. She gives 29 to her sister. How many are left?",
                options = listOf("55", "65", "53", "113"),
                correctIndex = 0,
                explanation = "84 - 29 = 55 stickers."
            )
        )
    ),
    Chapter(
        id = "math_3",
        subjectId = SubjectId.MATH,
        number = 3,
        title = "Multiplication Tables & Tricks",
        subtitle = "Repeated addition, times tables 2 to 12, and 2-digit multiplication",
        readMinutes = 5,
        summary = "Multiplication is a fast way to do repeated addition! Learning your times tables up to 12 makes multiplying bigger numbers quick and fun.",
        keyConcepts = listOf(
            KeyConcept(
                title = "Repeated Addition",
                explanation = "Adding the same number several times is multiplication.",
                example = "4 + 4 + 4 + 4 + 4 = 5 x 4 = 20"
            ),
            KeyConcept(
                title = "Order & Zero Rules",
                explanation = "Changing the order does not change the product (3 x 7 = 7 x 3). Any number multiplied by 0 is ALWAYS 0. Any number multiplied by 1 is itself.",
                example = "9 x 0 = 0 | 14 x 1 = 14"
            ),
            KeyConcept(
                title = "Multiplying by 10 and 100",
                explanation = "To multiply by 10, just add one zero at the end. To multiply by 100, add two zeros!",
                example = "24 x 10 = 240 | 8 x 100 = 800"
            )
        ),
        rememberTip = "Cool 9s Trick: For 9 x any digit (like 9 x 4), hold down finger #4. Fingers on the left = 3 (tens), fingers on the right = 6 (ones) -> 36!",
        referenceTitle = "Quick Times Table Helper",
        referenceRows = listOf(
            "6 x 7 = 42" to "6 x 8 = 48 | 6 x 9 = 54",
            "7 x 7 = 49" to "7 x 8 = 56 | 7 x 9 = 63",
            "8 x 8 = 64" to "8 x 9 = 72 | 9 x 9 = 81",
            "12 x 5 = 60" to "12 x 6 = 72 | 12 x 10 = 120"
        ),
        guideQuestions = listOf(
            GuideQuestion(
                id = "math_3_q1",
                type = QuestionType.WORD_PROBLEM,
                prompt = "Each packet holds 14 pencils. How many pencils are in 6 packets?",
                answer = "14 x 6 = (10 x 6) + (4 x 6) = 60 + 24 = 84 pencils."
            ),
            GuideQuestion(
                id = "math_3_q2",
                type = QuestionType.FILL_BLANK,
                prompt = "7 x 8 = 8 x _____ = _____",
                answer = "7 x 8 = 8 x 7 = 56"
            ),
            GuideQuestion(
                id = "math_3_q3",
                type = QuestionType.TRUE_FALSE,
                prompt = "True or False: 25 x 0 = 25.",
                answer = "False. Any number multiplied by 0 equals 0."
            )
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "math_3_qz1",
                question = "What is 8 x 7?",
                options = listOf("54", "56", "48", "63"),
                correctIndex = 1,
                explanation = "8 groups of 7 equal 56."
            ),
            QuizQuestion(
                id = "math_3_qz2",
                question = "A spider has 8 legs. How many legs do 9 spiders have?",
                options = listOf("64", "72", "81", "68"),
                correctIndex = 1,
                explanation = "9 x 8 = 72 legs."
            ),
            QuizQuestion(
                id = "math_3_qz3",
                question = "What is 35 x 10?",
                options = listOf("35", "305", "350", "3,500"),
                correctIndex = 2,
                explanation = "Multiplying a whole number by 10 adds one zero: 350."
            )
        )
    ),
    Chapter(
        id = "math_4",
        subjectId = SubjectId.MATH,
        number = 4,
        title = "Division & Equal Sharing",
        subtitle = "Sharing fairly, division facts, and remainders",
        readMinutes = 4,
        summary = "Division means sharing equally or making equal groups. It is the opposite of multiplication! Knowing multiplication facts helps you solve division in seconds.",
        keyConcepts = listOf(
            KeyConcept(
                title = "Parts of Division",
                explanation = "Dividend ÷ Divisor = Quotient. The Dividend is the total; the Divisor is the number of groups; the Quotient is how many in each group.",
                example = "24 ÷ 4 = 6 (24 is Dividend, 4 is Divisor, 6 is Quotient)"
            ),
            KeyConcept(
                title = "Remainder",
                explanation = "Sometimes a number does not divide evenly, and a little bit is left over. That leftover amount is called the Remainder.",
                example = "17 ÷ 5 = 3 with Remainder 2 (because 5 x 3 = 15, and 17 - 15 = 2)"
            ),
            KeyConcept(
                title = "Fact Families",
                explanation = "Multiplication and division live in families of 4 related facts.",
                example = "4 x 6 = 24 | 6 x 4 = 24 | 24 ÷ 4 = 6 | 24 ÷ 6 = 4"
            )
        ),
        rememberTip = "A remainder must ALWAYS be smaller than the divisor! And remember: you can NEVER divide a number by 0.",
        referenceTitle = "Division Rules",
        referenceRows = listOf(
            "N ÷ 1 = N" to "Any number divided by 1 is itself (18 ÷ 1 = 18)",
            "N ÷ N = 1" to "A number divided by itself is 1 (18 ÷ 18 = 1)",
            "0 ÷ N = 0" to "Zero divided by any number is 0 (0 ÷ 5 = 0)"
        ),
        guideQuestions = listOf(
            GuideQuestion(
                id = "math_4_q1",
                type = QuestionType.WORD_PROBLEM,
                prompt = "42 chocolates are shared equally among 6 friends. How many does each friend get?",
                answer = "42 ÷ 6 = 7 chocolates each."
            ),
            GuideQuestion(
                id = "math_4_q2",
                type = QuestionType.SHORT_QA,
                prompt = "Divide 29 by 4 and find the quotient and remainder.",
                answer = "4 x 7 = 28. So Quotient = 7, Remainder = 1."
            ),
            GuideQuestion(
                id = "math_4_q3",
                type = QuestionType.FILL_BLANK,
                prompt = "56 ÷ _____ = 8",
                answer = "7 (because 7 x 8 = 56)"
            )
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "math_4_qz1",
                question = "What is 63 ÷ 9?",
                options = listOf("6", "7", "8", "9"),
                correctIndex = 1,
                explanation = "9 x 7 = 63, so 63 ÷ 9 = 7."
            ),
            QuizQuestion(
                id = "math_4_qz2",
                question = "In 25 ÷ 4 = 6 R 1, what is the remainder?",
                options = listOf("25", "4", "6", "1"),
                correctIndex = 3,
                explanation = "4 x 6 = 24, leaving 1 leftover as the remainder."
            ),
            QuizQuestion(
                id = "math_4_qz3",
                question = "36 books are packed equally into 4 boxes. How many books per box?",
                options = listOf("8", "9", "7", "6"),
                correctIndex = 1,
                explanation = "36 ÷ 4 = 9 books in each box."
            )
        )
    ),
    Chapter(
        id = "math_5",
        subjectId = SubjectId.MATH,
        number = 5,
        title = "Fractions, Time & Shapes",
        subtitle = "Halves, quarters, reading clocks, and 2D/3D geometry",
        readMinutes = 5,
        summary = "Fractions describe equal parts of a whole pizza or cake! In this chapter, we also learn how to read clocks to 5 minutes and recognize flat (2D) and solid (3D) shapes around us.",
        keyConcepts = listOf(
            KeyConcept(
                title = "Numerator & Denominator",
                explanation = "In a fraction like 3/4, the top number (3) is the Numerator (parts taken), and the bottom number (4) is the Denominator (total equal parts).",
                example = "1/2 = half | 1/4 = quarter | 3/4 = three-quarters"
            ),
            KeyConcept(
                title = "Telling Time",
                explanation = "The short hand shows the Hour. The long hand shows Minutes (count by 5s around the clock). 1 hour = 60 minutes.",
                example = "Hour hand past 3, minute hand on 6 -> 3:30 (half past 3)."
            ),
            KeyConcept(
                title = "2D vs 3D Shapes",
                explanation = "2D shapes are flat (square, triangle, circle). 3D shapes have thickness and faces/edges/vertices (cube, sphere, cylinder, cone).",
                example = "A dice is a Cube (6 faces, 12 edges, 8 corners/vertices)."
            )
        ),
        rememberTip = "Remember 'D for Down'! The Denominator is always the DOWN (bottom) number in a fraction.",
        referenceTitle = "Time & Measurement Facts",
        referenceRows = listOf(
            "1 Hour" to "60 Minutes",
            "1 Day" to "24 Hours",
            "1 Meter" to "100 Centimeters",
            "1 Kilogram" to "1,000 Grams"
        ),
        guideQuestions = listOf(
            GuideQuestion(
                id = "math_5_q1",
                type = QuestionType.SHORT_QA,
                prompt = "A chocolate bar has 8 equal pieces. Sara eats 3 pieces. What fraction did she eat, and what fraction is left?",
                answer = "She ate 3/8. The fraction left is 5/8."
            ),
            GuideQuestion(
                id = "math_5_q2",
                type = QuestionType.SHORT_QA,
                prompt = "School starts at 8:15 AM and ends at 1:15 PM. How many hours is the school day?",
                answer = "From 8:15 AM to 1:15 PM is 5 hours."
            ),
            GuideQuestion(
                id = "math_5_q3",
                type = QuestionType.FILL_BLANK,
                prompt = "A cube has _____ flat square faces and _____ corners (vertices).",
                answer = "6 flat square faces and 8 corners (vertices)."
            )
        ),
        quizQuestions = listOf(
            QuizQuestion(
                id = "math_5_qz1",
                question = "In the fraction 2/5, what is the denominator?",
                options = listOf("2", "5", "7", "3"),
                correctIndex = 1,
                explanation = "The bottom number (5) is the denominator."
            ),
            QuizQuestion(
                id = "math_5_qz2",
                question = "Which 3D shape looks like a birthday party hat?",
                options = listOf("Cube", "Cylinder", "Cone", "Sphere"),
                correctIndex = 2,
                explanation = "A cone has a flat circle base and comes to a point at the top."
            ),
            QuizQuestion(
                id = "math_5_qz3",
                question = "How many minutes are in 2 hours?",
                options = listOf("60", "100", "120", "180"),
                correctIndex = 2,
                explanation = "1 hour = 60 minutes, so 2 hours = 60 x 2 = 120 minutes."
            )
        )
    )
)
