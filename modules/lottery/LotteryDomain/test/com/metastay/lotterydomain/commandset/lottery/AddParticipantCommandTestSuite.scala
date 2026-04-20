
package com.metastay.lotterydomain.commandset.lottery

import org.scalatest._
import com.iteration3.smile._
import com.iteration3.Smile._
import com.iteration3.smile.domain.command._
import com.metastay.lotterydomain.commandset.lottery.AddParticipantCommand._
import com.metastay.lotterystream.stream._

class AddParticipantCommandTestSuite extends FunSuite with SmilePerTest {
  test("add a participant", Tag("add"), ptest) {
    grab[AddParticipantCommandFixture]
      .given(LotteryCreated("TestLottery", 1000))
      .when(Input(lotteryName="TestLottery", participantName="John"))
      .expectEventRaised(EventRaised(ParticipantAdded(lotteryName="TestLottery", participantName="John")))
  }

  test("add participant with same name", Tag("duplicate"), ntest) {
    grab[AddParticipantCommandFixture]
      .given(LotteryCreated("TestLottery", 1000),
        ParticipantAdded(lotteryName="TestLottery", participantName="John"))
      .when(Input(lotteryName="TestLottery", participantName="John"))
      .expectPreFail
  }
}

     