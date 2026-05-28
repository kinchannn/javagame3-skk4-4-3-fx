import javafx.scene.image.Image;

/**
 * 敵３２ ドムフライ
 */
public class KSpriteT32 extends KSpriteT00 implements KConstant {

	/** 場所 */
	private		int					pos			= 0;

	/** 方向 */
	private		int					hoko		= 0;

	/** 時間 */
	private		int					time		= 0;

	/** フェーズ */
	private		int					phase		= 0;

	/** 被弾数 */
	private		int					hidan		= 0;

	/** スプライトグループ */
	private		KSpriteGroupT32		spriteGroup	= null;

	/**
	 * イメージ初期化
	 * <pre>
	 * イメージの取り込みを行います。
	 * </pre>
	 */
	public static void initImage() {

		Image imageT32_00 = null;
		Image imageT32_01 = null;
		Image imageT32_02 = null;
		Image imageT32_03 = null;

		imageT32_00 = KImage.getImage("image/imageT32_00.gif");
		imageT32_01 = KImage.getImage("image/imageT32_01.gif");
		imageT32_02 = KImage.getImage("image/imageT32_02.gif");
		imageT32_03 = KImage.getImage("image/imageT32_03.gif");

		KSpriteT32.setImage(KSpriteT32.class, new Image[]{
			imageT32_00,
			imageT32_01,
			imageT32_02,
			imageT32_03
		});

	} // end initImage

	/**
	 * コンストラクタ
	 * @param panel KPanel
	 * @param pos 位置 0から2で指定
	 */
	public KSpriteT32(KPanel panel, int pos, KSpriteGroupT32 spriteGroup){

		super(panel);

		// 位置を保持
		this.pos = pos;

		// スプライトグループを保持
		this.spriteGroup = spriteGroup;

		// 方向
		hoko = pos % 2;

		// イメージ初期化
		setImage(hoko);

		// 位置を設定
		super.setLayoutX((hoko == 0)?-getWidth() - 16: WIDTH);
		super.setLayoutY(pos * 100 + 20);

	} // end KSpriteT32

	/**
	 * 実行
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * <pre>
	 */
	public void run(){

		// 親クラスを実行する
		super.run();

		// 時間＋１
		time++;

		double x = super.getLayoutX();
		double y = super.getLayoutY();

		// フェーズ単位で分ける
		switch(phase){

			case 0:

				// 右方向
				if(hoko == 0){
					// 表示位置まで
					if(x < 0){
						// 前進
						x = x + 2;
					}

				// 左方向
				}else if(hoko == 1){
					// 表示位置まで
					if(x > WIDTH - getWidth()){
						// 前進
						x = x - 2;
					}

				}

				// 1.5秒
				if(time >= 90){
					// フェーズを進める
					phase++;
					// 時間を初期化
					time = 0;
				}

				// ブレイク
				break;

			case 1:

				// 右方向
				if(hoko == 0){

					// 前進
					x = x + 8;

					// 外に出たら、
					if(x > 600){

						// X位置を修正
						x = 616;

						// 方向を反対にする
						hoko = 1;

						// イメージ初期化
						setImage(hoko);

						// フェーズを進める
						phase++;

						// 時間を初期化
						time = 0;

					} // end if 外に出たら

				// 左方向
				}else if(hoko == 1){

					// 前進
					x = x - 8;

					// 外に出たら、
					if(x < -getWidth()){

						// X位置を修正
						x = -getWidth() - 16;

						// 方向を反対にする
						hoko = 0;

						// イメージ初期化
						setImage(hoko);

						// フェーズを進める
						phase++;

						// 時間を初期化
						time = 0;

					} // end if 外に出たら

				}

				// ビームを発射する場合、
				if(time == 15 || time == 20 || time == 25 || time == 30 || time == 35){

					// ビーム発射
					KSpriteT99 spriteT99 = new KSpriteT99(super.getKPanel(), this, 0d, 6d);
					super.getKPanel().addSprite(LAYOUT_TEKI, spriteT99);

				} // end if  ビームを発射する場合

				// ブレイク
				break;

			case 2:

				// 1.0秒
				if(time <= 60){

					// 何もしない

				// 1.0秒
				}else{

					// フェーズを進める
					phase = 0;
					// 時間を初期化
					time = 0;

				}

				// ブレイク
				break;

			default:

				// ブレイク
				break;

		} // end switch フェーズ単位で分ける

		super.setLayoutX(x);
		super.setLayoutY(y);

	} // end run

	/**
	 * イメージ設定
	 * @imagePhase イメージフェーズ
	 */
	public void setImage(int imagePhase){

		// 爆発している場合、
		if(isBomb()){
			// リターン
			return;
		}

		// スーパークラスを呼び出す
		super.setImage(imagePhase);

	} // end setImage

	/**
	 * 爆発
	 */
	public void bomb(){

		// 被弾数＋１
		hidan++;

		// 被弾数が16未満の場合、
		if(hidan < 16){

			// 耐える音
			((KCtrlSKK)panel.getKCtrl()).startWaveTekiTaeru();

			// リターン
			return;

		}

		// 500点
		((KCtrlSKK)panel.getKCtrl()).addScore(500);

		super.bomb();

		// スプライトグループに削除を通知
		spriteGroup.removeSprite();

	} // end bomb

}
