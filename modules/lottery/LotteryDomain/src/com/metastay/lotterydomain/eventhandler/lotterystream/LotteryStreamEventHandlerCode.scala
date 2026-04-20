
package com.metastay.lotterydomain.eventhandler.lotterystream

import com.iteration3.smile._
import com.iteration3.smile.stream.EventContext
import com.metastay.lotterymongo.lottery._
import com.metastay.lotterystream.stream._

object LotteryStreamEventHandlerCode  extends LotteryStream.Group {

  override def handleException(event: LotteryStreamEvent, context: EventContext, throwable: Throwable): Unit = {
    appLogger.error("LotteryStreamEventHandler failed: " + throwable.stackTraceString(50))
  }

  override def handle(event: LotteryCreated, context: EventContext): Unit =
    LotteryWriter().save(LotteryRow(lotteryName = event.lotteryName, open = true))

  override def handle(event: ParticipantAdded, context: EventContext): Unit = {
    val q = LotteryQuery().lotteryName.is(event.lotteryName)
    val u = LotteryUpdate().participantList.addToSet(event.participantName)
    LotteryWriter().updateOne(q, u)
  }

  override def handle(event: LotteryRan, context: EventContext): Unit = {
    val q = LotteryQuery().lotteryName.is(event.lotteryName)
    val u = LotteryUpdate().open.set(false)
    LotteryWriter().updateOne(q, u)
  }
}

     