/**
 * 地面 高速遠くの地面
 */
public class KSpriteGroupX02 extends KSpriteGroup implements KConstant {

	private			int			pat			= 0;

	/**
	 * コンストラクタ
	 */
	public KSpriteGroupX02(KPanel panel, String storyParam){

		super(panel);

		if(storyParam != null){

			this.pat = Integer.parseInt(storyParam);

		}

	}

	/**
	 * 実行メソッド
	 */
	public void run(){

		// パターンで分ける
		switch(this.pat){

			// 穴の開いたパネル
			case 0:

				// 一定時間経過の場合、
				if((time % 32) == 0){

					for(int i = -16; i < 600; i = i + 32){
						KSpriteX02 spriteX02 = new KSpriteX02(super.getKPanel(), i);
						super.getKPanel().addSprite(LAYOUT_JIMEN_0, spriteX02);
					}

				} // end if 一定時間経過の場合

				break;

			// 穴の開いたパネルと開いていないパネル
			case 1:

				// 一定時間経過の場合、
				if((time % 24) == 0){

					for(int i = -16; i < 600; i = i + 32){
						KSpriteX02 spriteX02 = new KSpriteX02(super.getKPanel(), i);
						spriteX02.setImage((time / 16) % 2);
						super.getKPanel().addSprite(LAYOUT_JIMEN_0, spriteX02);
					}

				} // end if 一定時間経過の場合

				break;

			default:

				break;

		} // end switch パターンで分ける

		// 8.0秒、
		if(time >= 480){
			// スプライトグループを削除
			super.getKPanel().removeSpriteGroup(this);
		}

	} // end run

}
