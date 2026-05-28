import java.util.List;
import javafx.scene.image.Image;

/**
 * 敵１５ KA-MD01 シンプルホワイト
 */
public class KSpriteT15 extends KSpriteT00 implements KConstant {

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

		Image imageT15 = null;

		imageT15 = KImage.getImage("image/imageT15.gif");

		KSpriteT15.setImage(KSpriteT15.class, imageT15);

	} // end initImage

	/**
	 * コンストラクタ
	 * @param panel KPanel
	 * @param pos 編隊ポジション
	 * @param storyParam ビーム発射位置
	 */
	public KSpriteT15(KPanel panel, String storyParam){

		super(panel);

		// X位置：編隊ポジションを設定
		super.setLayoutX(Math.random() * (WIDTH - this.getWidth()));

		super.setLayoutY(-getHeight());

		// ビーム発射位置が設定されている場合、
		if(storyParam != null){
			beamY = Integer.parseInt(storyParam);
		}

	} // end KSpriteT15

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

		//
		// 壁当たり判定
		//

		// スプライト一覧取得
		List spriteLst = panel.getSpriteLst(LAYOUT_JIMEN_2);

		// スプライト一覧の件数を取得
		int countSpriteLst = spriteLst.size();

		// スプライト一覧の件数分、ループ
		for(int i = 0; i < countSpriteLst; i++){

			// スプライトを取得
			KSprite sprite = (KSprite)spriteLst.get(i);

			// 壁の場合 または バリケードの場合、
			if(sprite instanceof KSpriteK02 || sprite instanceof KSpriteG39){

				// スプライトXY取得
				double xSpriteK02 = sprite.getLayoutX();
				double ySpriteK02 = sprite.getLayoutY();

				// 大きさ取得
				double widthSpriteK02 = sprite.getFitWidth();
				double heightSpriteK02 = sprite.getFitHeight();

				// 当たり判定
				if(x - 32 < xSpriteK02 && xSpriteK02 < (x + this.getWidth()) &&
					y - 32 < ySpriteK02 && ySpriteK02 < (y + this.getHeight())){

					// 壁に当たる
					y = ySpriteK02 - 32;

				} // end if

			} // end if

		} // end for スプライト一覧の件数分、ループ

		// 画面の外に出た場合、
		if(y > HEIGHT){
			// スプライトを消す
			super.removeSprite();
		}

		super.setLayoutY(y);

		// ビームを発射する場合、
		if(!flgBeam && beamY != -1 && y > beamY){

			// ビーム発射
			flgBeam = true;

			KSpriteT99 spriteT99 = new KSpriteT99(super.getKPanel(), this, 2);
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
