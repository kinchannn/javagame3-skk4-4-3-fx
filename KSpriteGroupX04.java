/**
 * レッドロック
 */
public class KSpriteGroupX04 extends KSpriteGroup implements KConstant {

	/**
	 * コンストラクタ
	 */
	public KSpriteGroupX04(KPanel panel){

		super(panel);

		// フェニックス レッドロック
		((KCtrlSKK)panel.getKCtrl()).startAsteT35();

	}

	/**
	 * 実行メソッド
	 */
	public void run(){

		// 一定時間経過の場合、
		if((time % 3) == 0){

			KSpriteX04 spriteX04 = new KSpriteX04(super.getKPanel());

			super.getKPanel().addSprite(LAYOUT_STAR, spriteX04);

		}

		// 5.0秒、
		if(time >= 300){

			// フェニックス レッドロック
			((KCtrlSKK)panel.getKCtrl()).stopAsteT35();

			// スプライトグループを削除
			super.getKPanel().removeSpriteGroup(this);

		}

	} // end run

}
