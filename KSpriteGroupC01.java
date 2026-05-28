import java.util.List;
import javafx.scene.Node;
import javafx.scene.text.Font;

/**
 * クリア
 */
public class KSpriteGroupC01 extends KSpriteGroup implements KConstant {

	private		KText		kTextClear	= null;

	/**
	 * コンストラクタ
	 */
	public KSpriteGroupC01(KPanel panel){

		super(panel);

		// ストーリーを停止する
		((KCtrlSKK)panel.getKCtrl()).getKStory().stop();

		// スプライト一覧取得
		List<Node> spriteLst = panel.getSpriteLst(LAYOUT_JIBUN);

		// スプライト一覧の件数を取得
		int countSpriteLst = spriteLst.size();

		// スプライト一覧の件数分、ループ
		for(int i = 0; i < spriteLst.size(); i++){

			// スプライトを取得
			KSprite sprite = (KSprite)spriteLst.get(i);

			// nullの場合、
			if(sprite == null){
				// コンティニュー
				continue;
			}

			// 自機２号機の場合、
			if(sprite instanceof KSpriteShip2){

				// 自機２号機を離脱
				((KSpriteShip2)sprite).ridatu();

			} // end if

		} // end for スプライト一覧の件数分、ループ

	} // end KSpriteGroupC01

	/**
	 * 実行
	 */
	public void run(){

		// 一定時間経過の場合、
		if(time <= 64 && (time % 16) == 0){

			// 横１列分の地面を生成
			for(int i = 0; i < 600; i = i + 32){
				KSpriteJ02 spriteJ02 = new KSpriteJ02(super.getKPanel(), i);
				super.getKPanel().addSprite(LAYOUT_JIMEN_0, spriteJ02);
			}

		}

		// 地面が非表示になったら、
		if(time == 320){

			// ステージクリア
			KCtrlSKK kCTrlSKK = (KCtrlSKK)(super.getKPanel().getKCtrl());
			kCTrlSKK.stageClear();

			// メッセージ表示
			kTextClear = new KText(super.getKPanel(), 230, 250);
			kTextClear.setFont(Font.font("HG丸ｺﾞｼｯｸM-PRO", 16));
			super.getKPanel().addText(LAYOUT_TEXT, kTextClear);
			kTextClear.setText("STAGE ".concat(Integer.toString(kCTrlSKK.getStage())).concat(" CLEAR"));

		// ステージクリア表示終わりになったら、
		}else if(time == 720){

			// パネルを取得
			KPanel panel = super.getKPanel();

			// メッセージを非表示
			panel.removeText(LAYOUT_TEXT, kTextClear);

			// コントロールクラス取得
			KCtrlSKK kCTrlSKK = (KCtrlSKK)(panel.getKCtrl());

			// 地面のスプライト層を初期化
			panel.initKSpriteLstInLayout(LAYOUT_JIMEN_0);

			// 地面のスプライト層を初期化
			panel.initKSpriteLstInLayout(LAYOUT_JIMEN_1);

			// 敵のスプライト層を初期化
			panel.initKSpriteLstInLayout(LAYOUT_TEKI);

			// ステージ＋１
			kCTrlSKK.addStage();

			// フェーズ再開
			kCTrlSKK.restart();

			// ストーリをスタート
			kCTrlSKK.getKStory().start();

			// 自クラスを削除
			super.getKPanel().removeSpriteGroup(this);

		}

	} // end run

}
