import javafx.scene.image.Image;

/**
 * 敵０２ KK-01 キラー
 */
public class KSpriteT02 extends KSpriteT00 implements KConstant {

	/** ビーム発射フラグ */
	private		int			beamY		= -1;

	/** ビーム発射位置 */
	private		boolean		flgBeam		= false;

	/**
	 * イメージ初期化
	 * <pre>
	 * イメージの取り込みを行います。
	 * </pre>
	 */
	public static void initImage() {

		Image imageT02 = null;

		imageT02 = KImage.getImage("image/imageT01.gif");

		KSpriteT02.setImage(KSpriteT02.class, imageT02);

	} // end initImage

	/**
	 * コンストラクタ
	 * @param panel KPanel
	 * @param pos 編隊ポジション
	 * @param storyParam ビーム発射位置
	 */
	public KSpriteT02(KPanel panel, int pos, String storyParam){

		super(panel);

		// X位置：編隊ポジションを設定
		super.setLayoutX(WIDTH - (pos + 1) * (WIDTH / 11));

		super.setLayoutY(-getHeight());

		// ビーム発射位置が設定されている場合、
		if(storyParam != null){
			// ビーム発射位置を保存
			beamY = Integer.parseInt(storyParam);
		}

	} // end KSpriteT02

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
