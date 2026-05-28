import javafx.scene.image.Image;

/**
 * 敵０１ KK-01 キラー
 */
public class KSpriteT01 extends KSpriteT00 implements KConstant {

	/** ビーム発射フラグ */
	private		boolean		flgBeam		= false;

	/** ビーム発射位置 */
	private		int			beamY		= -1;

	/**
	 * イメージ初期化
	 * <pre>
	 * イメージの取り込みを行います。
	 * </pre>
	 */
	public static void initImage() {

		Image imageT01 = null;

		imageT01 = KImage.getImage("image/imageT01.gif");

		KSpriteT01.setImage(KSpriteT01.class, imageT01);

	} // end initImage

	/**
	 * コンストラクタ
	 * @param panel KPanel
	 * @param pos 編隊ポジション
	 * @param storyParam ビーム発射位置
	 */
	public KSpriteT01(KPanel panel, int pos, String storyParam){

		super(panel);

		// X位置：編隊ポジションを設定
		super.setLayoutX(pos * (WIDTH / 11));

		super.setLayoutY(-getHeight());

		// ビーム発射位置が設定されている場合、
		if(storyParam != null){
			beamY = Integer.parseInt(storyParam);
		}

	} // end KSpriteT01

	/**
	 * 実行
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * <pre>
	 */
	public void run(){

		// 親クラスを実行する
		super.run();

		double x = super.getLayoutX();
		double y = super.getLayoutY();

		// 前進
		y = y + 4;

		// 画面の外に出た場合、
		if(y > HEIGHT){
			// スプライトを消す
			super.removeSprite();
		}

		super.setLayoutX(x);
		super.setLayoutY(y);

		// ビームを発射する場合、
		if(!flgBeam && beamY != -1 && y > beamY){

			// ビーム発射
			flgBeam = true;

			KSpriteT99 spriteT99 = new KSpriteT99(super.getKPanel(), this, 4);
			super.getKPanel().addSprite(LAYOUT_TEKI, spriteT99);

		} // end if  ビームを発射する場合

	} // end run

	/**
	 * 爆発
	 */
	public void bomb(){

		// 100点
		((KCtrlSKK)panel.getKCtrl()).addScore(100);

		super.bomb();

	} // end bomb

}
