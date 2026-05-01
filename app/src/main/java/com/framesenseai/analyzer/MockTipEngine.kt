package com.framesenseai.analyzer

import com.framesenseai.model.CoachMode
import com.framesenseai.model.CoachTip

class MockTipEngine {
    private var normalIndex = 0
    private var trickIndex = 0

    private val normalTips = listOf(
        "Move closer to your subject",
        "Find more light",
        "Hold steady",
        "Keep subject inside the frame",
        "Straighten the camera",
        "Lower the camera slightly",
        "Reduce empty space above the head",
        "Turn subject toward light"
    )

    private val trickTips = listOf(
        "Place your hand close to the camera",
        "Align the background object with your fingers",
        "Move the camera lower",
        "Ask the background subject to step back",
        "Keep both objects in the frame",
        "Hold steady for the illusion"
    )

    fun getNextTip(mode: CoachMode): CoachTip {
        // TODO: Replace with real AI/image analysis pipeline.
        return when (mode) {
            CoachMode.NORMAL -> {
                val message = normalTips[normalIndex % normalTips.size]
                normalIndex++
                CoachTip(message, priority = 1, category = "composition")
            }

            CoachMode.TRICK -> {
                val message = trickTips[trickIndex % trickTips.size]
                trickIndex++
                CoachTip(message, priority = 1, category = "forced_perspective")
            }
        }
    }
}
