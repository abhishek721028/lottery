
package com.metastay.lotterydomain.commandset.lottery

import org.scalatest._
import com.iteration3.smile._
import com.iteration3.Smile._
import com.iteration3.smile.domain.command._
import com.metastay.lotterydomain.commandset.lottery.CreateCommand._
import com.metastay.lotterymongo.lottery.LotteryWriter
import com.metastay.lotterystream.stream.LotteryCreated

class CreateCommandTestSuite extends FunSuite with SmilePerTest {
  test("create first lottery", Tag("create"), ptest) {
    LotteryWriter().drop()
    grab[CreateCommandFixture]
      .given()
      .when(Input("TestLottery", 200))
      .expectEventRaised(EventRaised(LotteryCreated("TestLottery", 200)))
  }

  test("create new lottery with same name", Tag("duplicate"), ntest) {
    LotteryWriter().drop()
    grab[CreateCommandFixture]
      .given(LotteryCreated("TestLottery", 100))
      .when(Input("TestLottery", 200))
      .expectPreFail("lotterMustNotExist")
  }
}

     