import java.util.*;

/**
 * 敵５４ ドック
 */
public class KSpriteGroupT54 extends KSpriteGroup implements KConstant {

	/**	位置 */
	public static final int			LEFT			= 1;
	public static final int			RIGHT			= 2;
	public static final int			UP				= 3;
	public static final int			DOWN			= 4;
	public static final int			CENTER			= 5;
	public static final int			SIDE			= 6;

	/** フェーズ */
	private			int				phase			= 0;

	/** ドック上 */
	private			KSpriteT54		spriteT54_U		= null;

	/** ドック中 */
	private			KSpriteT54		spriteT54_C		= null;

	/** ドック横 */
	private			KSpriteT54		spriteT54_S		= null;

	/** ドック下 */
	private			KSpriteT54		spriteT54_D		= null;

	/**
	 * コンストラクタ
	 * @param panel KPanel
	 * @param storyParam
	 *        1文字目 方向       "R"−右 ／ "L"−左
	 *        2文字目 吊り下げ物 "0"−なし ／ "1"−砲台
	 */
	public KSpriteGroupT54(KPanel panel, String storyParam){

		super(panel);

		// 方向取得
		String strPlace = storyParam.substring(0, 1);

		// 吊り下げ物取得
		String strChar = storyParam.substring(1, 2);

		//
		// ドック上
		//

		spriteT54_U = new KSpriteT54(super.getKPanel(), this, UP, strPlace);

		// スプライトを追加
		super.getKPanel().addSprite(LAYOUT_TEKI_UP, spriteT54_U);

		//
		// ドック中
		//

		spriteT54_C = new KSpriteT54(super.getKPanel(), this, CENTER, strPlace);

		// スプライトを追加
		super.getKPanel().addSprite(LAYOUT_JIMEN_1, spriteT54_C);

		//
		// ドック横
		//

		// 吊り下げ物＝砲台の場合、
		if(strChar.equals("1")){

			spriteT54_S = new KSpriteT54(super.getKPanel(), this, SIDE, strPlace);

			// スプライトを追加
			super.getKPanel().addSprite(LAYOUT_JIMEN_1, spriteT54_S);

		} // end if 吊り下げ物＝砲台の場合

		//
		// ドック下
		//

		spriteT54_D = new KSpriteT54(super.getKPanel(), this, DOWN, strPlace);

		// スプライトを追加
		super.getKPanel().addSprite(LAYOUT_JIMEN_1, spriteT54_D);

	} // end KSpriteGroupT54

	/**
	 * 実行
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * <pre>
	 */
	public void run(){

		// フェーズにより切り替え
		switch(phase){

			// フェーズ０
			case 0:

				// ブレイク
				break;

			// フェーズ１
			case 1:

				// ブレイク
				break;

			// フェーズ２
			case 2:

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

		// ドック上に落下を通知
		spriteT54_U.fall();

		// ドック横が存在する場合、
		if(spriteT54_S != null){
			// ドック横に落下を通知
			spriteT54_S.fall();
		}

	} // end removeSprite

	/**
	 * Y移動量設定
	 * <pre>
	 * Y移動量を設定します。
	 * <pre>
	 * @param my Y移動量
	 */
	public void setMY(double my){

		// ドック上
		spriteT54_U.setMY(my);

		// ドック中
		spriteT54_C.setMY(my);

		// ドック横
		if(spriteT54_S != null){
			spriteT54_S.setMY(my);
		}

		// ドック下
		spriteT54_D.setMY(my);

	} // end setMY

}
