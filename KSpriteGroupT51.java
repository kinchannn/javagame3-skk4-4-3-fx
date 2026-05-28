import java.util.*;

/**
 * 敵５１ KK-0711-51 旧型戦艦 ゴル （ゴル級）
 */
public class KSpriteGroupT51 extends KSpriteGroup implements KConstant {

	/** フェーズ */
	private			int				phase			= 0;

	/** 主砲の数 */
	private			int				COUNT_SYUHO		= 3;

	/** 速射砲の数 */
	private			int				COUNT_SOKUSYAHO	= 10;

	/** 残機 */
	private			int				remaining		= 0;

	/** 戦艦 */
	private			KSpriteT51		spriteT51		= null;

	/** 主砲 */
	private			KSpriteT52[]	spriteT52s		= null;

	/** 速射砲 */
	private			KSpriteT53[]	spriteT53s		= null;

	/**
	 * コンストラクタ
	 * @param panel KPanel
	 */
	public KSpriteGroupT51(KPanel panel){

		super(panel);

		// ストーリーを停止する
		((KCtrlSKK)panel.getKCtrl()).getKStory().stop();

		//
		// 戦艦
		//

		// スプライトを生成
		spriteT51 = new KSpriteT51(super.getKPanel(), this);

		// 位置を設定
		spriteT51.setLayoutX(WIDTH);
		spriteT51.setLayoutY(16);

		// スプライトを追加
		super.getKPanel().addSprite(LAYOUT_JIMEN_0, spriteT51);

		//
		// 主砲
		//

		// スプライト一覧を生成
		spriteT52s = new KSpriteT52[3];

		// 主砲の数分、ループ
		for(int i = 0; i < COUNT_SYUHO; i++){

			// スプライトを生成
			KSpriteT52 spriteT52 = new KSpriteT52(super.getKPanel(), this);

			// スプライトをスプライト一覧に設定
			spriteT52s[i] = spriteT52;

			// 位置を設定

			// X
			switch(i){
				case 0:
					spriteT52.setLayoutX(WIDTH + 384);
					break;
				case 1:
					spriteT52.setLayoutX(WIDTH + 384 + 144);
					break;
				case 2:
					spriteT52.setLayoutX(WIDTH + 384 + 416);
					break;
				default:
					break;
			} // end switch X

			// Y
			spriteT52.setLayoutY(16 + 24);

			// スプライトを追加
			super.getKPanel().addSprite(LAYOUT_JIMEN_1, spriteT52);

		} // end for 主砲の数分、ループ

		//
		// 速射砲
		//

		// スプライト一覧を生成
		spriteT53s = new KSpriteT53[10];

		// 速射砲の数分、ループ
		for(int i = 0; i < COUNT_SOKUSYAHO; i++){

			// スプライトを生成
			KSpriteT53 spriteT53 = new KSpriteT53(super.getKPanel(), this);

			// スプライトをスプライト一覧に設定
			spriteT53s[i] = spriteT53;

			// 位置を設定

			// X
			spriteT53.setLayoutX(WIDTH + 320 + 320 + (i % 5) * 32);

			// Y
			spriteT53.setLayoutY(16 + (i / 5) * 160);

			// スプライトを追加
			super.getKPanel().addSprite(LAYOUT_JIMEN_1, spriteT53);

		} // end for 速射砲の数分、ループ

		remaining = COUNT_SYUHO + COUNT_SOKUSYAHO;

		// 出現音
		((KCtrlSKK)panel.getKCtrl()).startWaveT51();

	} // end KSpriteGroupT51

	/**
	 * 実行
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * <pre>
	 */
	public void run(){

		// 戦艦の位置を取得
		double xSpriteT51 = spriteT51.getLayoutX();

		// フェーズにより切り替え
		switch(phase){

			// フェーズ０
			case 0:

				// 定位置に付くまで
				if(xSpriteT51 > -356){

					// 戦艦を移動
					xSpriteT51 = xSpriteT51 - 2;
					spriteT51.setLayoutX(xSpriteT51);

					// 主砲の数分、ループ
					for(int i = 0; i < COUNT_SYUHO; i++){

						// スプライト一覧よりスプライトを取得
						KSpriteT52 spriteT52 = spriteT52s[i];

						// 主砲の位置を取得
						double xSpriteT52 = spriteT52.getLayoutX();

						// 主砲を移動
						xSpriteT52 = xSpriteT52 - 2;
						spriteT52.setLayoutX(xSpriteT52);

					} // end for 主砲の数分、ループ

					// 速射砲の数分、ループ
					for(int i = 0; i < COUNT_SOKUSYAHO; i++){

						// スプライト一覧よりスプライトを取得
						KSpriteT53 spriteT53 = spriteT53s[i];

						// 速射砲の位置を取得
						double xSpriteT53 = spriteT53.getLayoutX();

						// 速射砲を移動
						xSpriteT53 = xSpriteT53 - 2;
						spriteT53.setLayoutX(xSpriteT53);

					} // end for 速射砲の数分、ループ

				// 定位置に付いたら
				}else{

					// フェーズ切り替え
					phase++;

				}

				// ブレイク
				break;

			// フェーズ１
			case 1:

				// 時間が来たら、
				if(time > (480 - (COUNT_SYUHO + COUNT_SOKUSYAHO - remaining) * 10)){

					// 時間を戻す
					time = 0;

					// 確率
					double ritu = Math.random();

					// 20％
					if(ritu < 0.2){

						// リボを投入
						KSpriteGroupT05 spriteGroupT05 = new KSpriteGroupT05(super.getKPanel(), "100");

						// パネルにスプライトグループを追加
						panel.addSpriteGroup((KSpriteGroup)spriteGroupT05);

					// 20％
					}else if(ritu < 0.4){

						// キラーを投入
						KSpriteGroupT01 spriteGroupT01 = new KSpriteGroupT01(super.getKPanel(), "100");

						// パネルにスプライトグループを追加
						panel.addSpriteGroup((KSpriteGroup)spriteGroupT01);

					// 20％
					}else if(ritu < 0.6){

						// キラーを投入
						KSpriteGroupT02 spriteGroupT02 = new KSpriteGroupT02(super.getKPanel(), "100");

						// パネルにスプライトグループを追加
						panel.addSpriteGroup((KSpriteGroup)spriteGroupT02);

					// 20％
					}else if(ritu < 0.8){

						// アスターを投入
						KSpriteGroupT04 spriteGroupT04 = new KSpriteGroupT04(super.getKPanel());

						// パネルにスプライトグループを追加
						panel.addSpriteGroup((KSpriteGroup)spriteGroupT04);

					// 20％
					}else{

						// ルーパーを投入
						KSpriteGroupT07 spriteGroupT07 = new KSpriteGroupT07(super.getKPanel(), "9");

						// パネルにスプライトグループを追加
						panel.addSpriteGroup((KSpriteGroup)spriteGroupT07);

					}

				} // end if 時間が来たら

				// ブレイク
				break;

			// フェーズ２
			case 2:

				// 見えなくなるまで
				if(-spriteT51.getWidth() < xSpriteT51){

					// 戦艦を移動
					xSpriteT51 = xSpriteT51 - 2;
					spriteT51.setLayoutX(xSpriteT51);

				// 見えなくなったら
				}else{

					// 出現音終わり
					((KCtrlSKK)panel.getKCtrl()).stopWaveT51();

					// ストーリーを再開する
					((KCtrlSKK)panel.getKCtrl()).getKStory().start();

					// スプライトグループを消す
					super.getKPanel().removeSpriteGroup(this);

				} // end if

				// ブレイク
				break;

			default:

				// ブレイク
				break;

		} // end switch

	} // end run

	/**
	 * スプライト削除
	 * <pre>
	 * スプライトグループで管理しているスプライトを削除します。
	 * <pre>
	 */
	public void removeSprite(){

		// 残機−１
		remaining--;

		// 残機が無くなった場合、
		if(remaining == 0){

			// 時間を戻す
			time = 0;

			// 出現音終わり
			((KCtrlSKK)panel.getKCtrl()).stopWaveT51();

			// フェーズ切り替え
			phase++;

		}

	} // end removeSprite

}
