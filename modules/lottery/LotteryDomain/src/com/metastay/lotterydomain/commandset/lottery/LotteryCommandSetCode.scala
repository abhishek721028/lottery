

package com.metastay.lotterydomain.commandset.lottery
import com.iteration3.smile._
import com.metastay.lotterymongo.lottery.{LotteryQuery, LotteryRow, LotteryUpdate, LotteryWriter}
import com.metastay.lotterystream.stream._

class LotteryCommandSetCode(domainLogicRef:DomainLogicRef) extends LotteryCommandSetCommands {


//    override def create = CreateCommand {
//        import CreateCommand._;
//        input: Input =>
//            LotteryWriter().save(LotteryRow(lotteryName = input.lotteryName, amount = input.amount))
//    }
//
//    override def addParticipant = AddParticipantCommand {
//        import AddParticipantCommand._;
//        input: Input =>
//            val q = LotteryQuery().lotteryName.is(input.lotteryName)
//            val u = LotteryUpdate().participantList.addToSet(input.participantName)
//            LotteryWriter().updateOne(q, u)
//
//    }
//
//    override def run = RunCommand {
//        import RunCommand._;
//        input: Input =>
//            val q = LotteryQuery().lotteryName.is(input.lotteryName)
//            val participantList = q.findOne.get.participantList //To find the participantList
//            val winnerIndex = scala.util.Random.nextInt(participantList.size) //To find a winner Index
//            val winner = participantList(winnerIndex)
//            val u = LotteryUpdate().winner.set(Some(winner)).open.set(false)
//            LotteryWriter().updateOne(q, u)
//            Output(winner)
//    }

    override def create = CreateCommand {
        import CreateCommand._
        input: Input =>
            EventRaised(LotteryCreated(input.lotteryName, input.amount))
    }

    override def addParticipant = AddParticipantCommand {
        import AddParticipantCommand._
        input: Input =>
            EventRaised(ParticipantAdded(input.lotteryName, input.participantName,input.participantEmail))
    }

    override def run = RunCommand {
        import RunCommand._
        input: Input =>
            val participantCount = domainLogicRef.lottery.participantCount(input.lotteryName)
            val winnerIndex = scala.util.Random.nextInt(participantCount)
            val participantList = LotteryQuery().lotteryName.is(input.lotteryName).findOne.get.participantList
            val winner = participantList(winnerIndex)

            EventRaised(LotteryRan(input.lotteryName, winner)) -> Output(winner)
    }

}

      