

package lotteryplay.reader.lottery

import play.api._
import play.api.mvc._

import scala.concurrent._
import ExecutionContext.Implicits.global
import javax.inject.{Inject, Singleton}
import play.mvc.Results._
import play.api.libs.json.Json._
import com.iteration3.smile._
import com.metastay.lottery.data.Lottery
import com.metastay.lotteryreadmongo.lotteryread.LotteryReadQuery
import lotteryplay.reader.lottery._

@Singleton
class LotteryWebReaderCode @Inject()(cc: ControllerComponents) extends LotteryWebReaderTrait(cc) {



  override def lotteryList:Request[LotteryListView.Pre] => List[Lottery] = LotteryListView {
    import LotteryListView._
    request: Request[Input] =>
      val input = request.body;
      LotteryReadQuery().find.map(
        row =>
          Lottery(
            lotteryName = row.lotteryName,
            amount = row.amount,
            participantList =  row.participantList,
            status = if(row.open)  "OPEN" else "CLOSED",
            winner = row.winner
          )
      )
  }

  override def lotteryDetails: Request[LotteryDetailsView.Pre] => Lottery = LotteryDetailsView{
    import LotteryDetailsView._
    request: Request[Input] => val input = request.body
      val row = LotteryReadQuery().lotteryName.is(input.lotteryName).findOne.get
      new Lottery(
        lotteryName = row.lotteryName,
        amount = row.amount,
        participantList =  row.participantList,
        status = if (row.open) "OPEN" else "CLOSED",
        winner = row.winner
      )
  }
 
}
