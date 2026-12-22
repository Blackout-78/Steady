package com.blackout78.steady.core

data class Item(val title: String, val text: String)
data class Situation(val title: String, val hint: String, val steps: List<Item>, val warning: String)
data class Word(val word: String, val meaning: String, val insteadOf: String)
data class Phrase(val phrase: String, val meaning: String, val label: String)

const val DANGER = "Threats or contact: leave and call 911."

object Content {
    val situations = listOf(
        Situation("Someone is yelling", "Stay level. Short words.", listOf(
            Item("1. Pause", "One slow breath. Drop your shoulders."),
            Item("2. State it", "“You’re yelling.”"),
            Item("3. Direct", "“Lower your voice and tell me what you need.”"),
            Item("4. Hold", "“I’ll talk when it’s calm.”"),
            Item("5. Leave", "Walk away. Get help if needed.")), DANGER),
        Situation("Disrespect or attitude", "Name it. Set the limit.", listOf(
            Item("1. Pause", "One slow breath. Keep your face calm."),
            Item("2. State it", "“That was disrespectful.”"),
            Item("3. Direct", "“Speak to me with respect.”"),
            Item("4. Hold", "“I’ll continue when you do.”"),
            Item("5. Leave", "End the talk. Get help if needed.")), DANGER),
        Situation("Not listening", "Say it once, clearly.", listOf(
            Item("1. Get attention", "Say their name. Wait for eyes."),
            Item("2. Bottom line", "“I need ___.”"),
            Item("3. Check", "“Tell me what you heard.”"),
            Item("4. Repeat once", "Same words. Same calm voice."),
            Item("5. Move on", "“We’ll come back to this.”")), DANGER),
        Situation("I want to lash out", "Stop. Breathe. Then speak.", listOf(
            Item("1. Stop", "Hands still. Mouth closed."),
            Item("2. Breathe", "In for 4. Out for 6. Do it 3 times."),
            Item("3. Step back", "“I need a minute.”"),
            Item("4. Decide", "What outcome do I want?"),
            Item("5. Speak", "One calm, direct sentence.")),
            "If you might hurt someone, walk away now and get help."),
    )
    const val NO_WANT = "I don’t want to do it"

    val chores = listOf(
        "PT" to listOf(Item("Shoes on", "Start before you argue with yourself."), Item("10 minute warm-up", "Walk, then stretch."), Item("Main set", "Do what you planned."), Item("Log it", "Done or not done. Be honest.")),
        "Car" to listOf(Item("Engine off and cool", "Never open a hot radiator cap."), Item("Check fluids", "Oil, coolant, brake, washer."), Item("Check tires and lights", "Pressure, tread, every bulb."), Item("Clean it", "Trash out, then wipe down.")),
        "Room" to listOf(Item("Trash out", "Bag it and take it out."), Item("Laundry", "Dirty in the hamper. Clean put away."), Item("Surfaces", "Clear, then wipe."), Item("Floor", "Pick up, then vacuum or sweep.")),
        "Bathroom" to listOf(Item("Clear the counter", "Put items away."), Item("Sink and mirror", "Spray and wipe."), Item("Toilet", "Bowl, seat, base."), Item("Shower and floor", "Scrub, rinse, mop. Never mix cleaners.")),
    )

    val listening = listOf(
        "Focus" to listOf(Item("Look and stop", "Face them. Phone down."), Item("Let them finish", "No answer until they are done."), Item("Say again", "Missed it? Ask. Don’t guess.")),
        "Sum it up" to listOf(Item("Sum it up", "“So you need ___. Correct?”"), Item("Use your words", "Short version of what they said."), Item("Fix it", "If wrong, listen again and retry.")),
        "Body" to listOf(Item("Face", "Smile, frown, tight jaw."), Item("Hands", "Open, closed, pointing."), Item("Tone", "Louder or faster than their normal?"), Item("Change", "Compare with how they usually act.")),
    )
    val swap = Item("Instead of “Yeah, that’s cool”", "“I missed part of that. Say again?”")

    val speak = listOf(
        Item("1. Main point first", "Say the bottom line, then stop."),
        Item("2. Answer plainly", "If they ask, answer the question."),
        Item("3. Pause", "Let them confirm or move on."))

    val words = listOf(
        Word("Understood", "I heard you and I get it.", "Yes, I get what you’re saying"),
        Word("Unknown", "I don’t have that answer.", "I don’t know"),
        Word("Recommend", "This is what I think we should do.", "I think maybe we could"),
        Word("Say again", "Repeat what you just said.", "Can you say that again?"),
        Word("Confirm", "Tell me if this is correct.", "So is that right, or?"),
        Word("Negative", "No.", "I don’t really think so"),
        Word("Affirmative", "Yes.", "Yeah, I guess that works"),
        Word("Stop", "Quit that now.", "Can you maybe not do that?"),
        Word("Wait", "Give me a moment.", "Hang on, let me think for a sec"),
        Word("Clarify", "Explain what you mean.", "Wait, what are you trying to say?"),
        Word("Done", "It’s finished.", "Yeah, I went ahead and took care of it"),
        Word("Decline", "I won’t do it.", "I don’t know if I can, maybe not"))

    val phrases = listOf(
        Phrase("Embrace the suck", "It’s bad. Deal with it and keep going.", "Sourced and confirmed"),
        Phrase("Say again", "Repeat your last message.", "Sourced and confirmed"),
        Phrase("Bottom line up front", "Say the main point first.", "Sourced and confirmed"),
        Phrase("Discipline equals freedom", "Self-control now gives you more choices later.", "Phrase sourced. Meaning unsourced"),
        Phrase("Get comfortable being uncomfortable", "Get used to hard things so they stop stopping you.", "Use sourced. Origin unknown"))
}
