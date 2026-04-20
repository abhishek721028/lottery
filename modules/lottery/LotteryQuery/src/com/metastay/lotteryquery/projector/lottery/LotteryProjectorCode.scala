
package com.metastay.lotteryquery.projector.lottery

import com.iteration3.smile._
import com.iteration3.smile.stream.EventContext
import com.iteration3.smile.stream.DownstreamEHStrategy
import com.metastay.lotteryreadmongo.lotteryread._
import com.metastay.lotteryreadmongo.participant.{ParticipantRow, ParticipantWriter}
import com.metastay.lotterystream.stream._

object LotteryProjectorCode  extends LotteryProjector.Group {

  
      override def alreadyProjected(context:EventContext): Boolean = false
      override def handleException(event:com.metastay.lotterystream.stream.LotteryStreamEvent, context:EventContext, throwable:Throwable): DownstreamEHStrategy = ??




  override def project(event: LotteryCreated, context: EventContext): Unit = {
    LotteryReadWriter().save(LotteryReadRow(lotteryName = event.lotteryName, amount = event.amount, open = true))
  }

  override def project(event: ParticipantAdded, context: EventContext): Unit = {
    val q = LotteryReadQuery().lotteryName.is(event.lotteryName)
    val participantId = new Id()
    ParticipantWriter().insert(ParticipantRow(_id = participantId, name = event.participantName, email = event.participantEmail))
    val u = LotteryReadUpdate().participantList.addToSet(participantId.toString())
    LotteryReadWriter().updateOne(q, u)
  }

  override def project(event: LotteryRan, context: EventContext): Unit = {
    val q = LotteryReadQuery().lotteryName.is(event.lotteryName)
    val u = LotteryReadUpdate().open.set(false).winner.set(event.winner)
    LotteryReadWriter().updateOne(q, u)
  }
}

     