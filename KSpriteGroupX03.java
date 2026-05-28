/**
 * 地面 遠くの敵
 */
public class KSpriteGroupX03 extends KSpriteGroup implements KConstant {

	/**
	 * コンストラクタ
	 */
	public KSpriteGroupX03(KPanel panel){

		super(panel);

	}

	/**
	 * 実行メソッド
	 */
	public void run(){

		// 一定時間経過の場合、
		if((time % 12) == 0){

			KSpriteX03 spriteX03 = new KSpriteX03(super.getKPanel());

			// キャラを設定
			spriteX03.setImage((int)(Math.random() * 2));

			super.getKPanel().addSprite(LAYOUT_JIMEN_0, spriteX03);

		}

		// 10.0秒、
		if(time >= 600){
			// スプライトグループを削除
			super.getKPanel().removeSpriteGroup(this);
		}

	} // end run

}
