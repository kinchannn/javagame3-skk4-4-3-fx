import java.util.*;

/**
 * 敵５５ 架線
 */
public class KSpriteGroupT55 extends KSpriteGroup implements KConstant {

	/**	位置 */
	public static final int			LEFT			= 1;
	public static final int			RIGHT			= 2;
	public static final int			UP				= 3;
	public static final int			DOWN			= 4;
	public static final int			CENTER			= 5;
	public static final int			SIDE			= 6;

	/** フェーズ */
	private			int				phase			= 0;

	/** 架線上 */
	private			KSpriteT55		spriteT55_LU	= null;
	private			KSpriteT55		spriteT55_RU	= null;

	/** 架線中 */
	private			KSpriteT55		spriteT55_LC	= null;
	private			KSpriteT55		spriteT55_RC	= null;

	/** 架線横 */
	private			KSpriteT55		spriteT55_LS	= null;
	private			KSpriteT55		spriteT55_RS	= null;

	/** 架線下 */
	private			KSpriteT55		spriteT55_LD	= null;
	private			KSpriteT55		spriteT55_RD	= null;

	/**
	 * コンストラクタ
	 * @param panel KPanel
	 * @param storyParam
	 *        1文字目 吊り下げ物 "0"−なし ／ "1"−砲台左 ／ "2"−砲台右
	 */
	public KSpriteGroupT55(KPanel panel, String storyParam){

		super(panel);

		// 吊り下げ物取得
		String strChar = storyParam.substring(0, 1);

		//
		// 架線上
		//

		// スプライトを生成
		spriteT55_LU = new KSpriteT55(super.getKPanel(), this, UP, "L");

		// スプライトを追加
		super.getKPanel().addSprite(LAYOUT_TEKI_UP, spriteT55_LU);

		// スプライトを生成
		spriteT55_RU = new KSpriteT55(super.getKPanel(), this, UP, "R");

		// スプライトを追加
		super.getKPanel().addSprite(LAYOUT_TEKI_UP, spriteT55_RU);

		//
		// 架線中
		//

		// スプライトを生成
		spriteT55_LC = new KSpriteT55(super.getKPanel(), this, CENTER, "L");

		// スプライトを追加
		super.getKPanel().addSprite(LAYOUT_JIMEN_1, spriteT55_LC);

		// スプライトを生成
		spriteT55_RC = new KSpriteT55(super.getKPanel(), this, CENTER, "R");

		// スプライトを追加
		super.getKPanel().addSprite(LAYOUT_JIMEN_1, spriteT55_RC);

		//
		// 架線横
		//

		// 吊り下げ物＝砲台左の場合、
		if(strChar.equals("L")){

			// スプライトを生成
			spriteT55_LS = new KSpriteT55(super.getKPanel(), this, SIDE, "L");

			// スプライトを追加
			super.getKPanel().addSprite(LAYOUT_JIMEN_1, spriteT55_LS);

		// 吊り下げ物＝砲台右の場合、
		}else if(strChar.equals("R")){

			// スプライトを生成
			spriteT55_RS = new KSpriteT55(super.getKPanel(), this, SIDE, "R");

			// スプライトを追加
			super.getKPanel().addSprite(LAYOUT_JIMEN_1, spriteT55_RS);

		} // end if 吊り下げ物＝砲台の場合

		//
		// 架線下
		//

		// スプライトを生成
		spriteT55_LD = new KSpriteT55(super.getKPanel(), this, DOWN, "L");

		// スプライトを追加
		super.getKPanel().addSprite(LAYOUT_JIMEN_1, spriteT55_LD);

		// スプライトを生成
		spriteT55_RD = new KSpriteT55(super.getKPanel(), this, DOWN, "R");

		// スプライトを追加
		super.getKPanel().addSprite(LAYOUT_JIMEN_1, spriteT55_RD);

	} // end KSpriteGroupT55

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
	public void removeSprite(KSpriteT55 spriteT55){

		// 中左の場合、
		if(spriteT55 == spriteT55_LC){

			// 架線上に落下を通知
			spriteT55_LU.fall();

		// 中右の場合、
		}else if(spriteT55 == spriteT55_RC){

			// 架線上に落下を通知
			spriteT55_RU.fall();

		} // end if

		// 架線横が存在する場合、
		if(spriteT55_LS != null){
			// 架線横に落下を通知
			spriteT55_LS.fall();
		}

		// 架線横が存在する場合、
		if(spriteT55_RS != null){
			// 架線横に落下を通知
			spriteT55_RS.fall();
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
		spriteT55_LU.setMY(my);
		spriteT55_RU.setMY(my);

		// ドック中
		spriteT55_LC.setMY(my);
		spriteT55_RC.setMY(my);

		// ドック横
		if(spriteT55_LS != null){
			spriteT55_LS.setMY(my);
		}
		if(spriteT55_RS != null){
			spriteT55_RS.setMY(my);
		}

		// ドック下
		spriteT55_LD.setMY(my);
		spriteT55_RD.setMY(my);

	} // end setMY

}
