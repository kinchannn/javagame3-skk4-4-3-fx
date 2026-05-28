import javafx.scene.image.Image;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
 * 戦闘シーン
 */
public class KCanvasX01 extends KCanvas implements KConstant {

	/** イメージ */
	private	static Image	imageX01			= null;

	/** 時間 */
	private		int			time				= 0;

	/** 前景色 */
	private		Color		colorFill			= Color.YELLOW;

	/** 発射時間 */
	private		int[]		timeFires			= new int[3];

	/**
	 * イメージ初期化
	 * <pre>
	 * イメージの取り込みを行います。
	 * </pre>
	 */
	public static void initImage() {

		imageX01 = KImage.getImage("image/imageX01.gif");

	} // end initImage

	/**
	 * コンストラクタ
	 */
	public KCanvasX01(KPanel panel){

		super(panel, WIDTH + 200, HEIGHT);

		super.setLayoutY(-HEIGHT - 100);

		// 回転
		super.setRotate(30);

		// 発射時間一覧件数分、ループ
		for(int i = 0; i < 3; i++){
			// 発射時間を初期化
			timeFires[i] = (int)(Math.random() * 180);
		}

	}

	/**
	 * 実行
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * 継承先で定義をしてください。
	 * <pre>
	 */
	public void run(){

		// 時間＋１
		time++;

		// 時間計算
		time = (time > 1800)?0: time;

 		// 時間が経ったら、
		if(time % 2 == 0){

			// 位置を変更
			super.setLayoutY(super.getLayoutY() + 1);

			if(super.getLayoutY() > HEIGHT + 100){
				panel.removeCanvas(this);
			}

		}

		// GraphicsContextを取得
		GraphicsContext gc = super.getGraphicsContext2D();

		// クリア
		gc.clearRect(0, 0, WIDTH, HEIGHT);

		// 戦艦を描画
		gc.drawImage(imageX01, 500, 450, 125.7, 19.4);

		// 戦艦を描画
		gc.drawImage(imageX01, 550, 500, 125.7, 19.4);

		// 戦艦を描画
		gc.drawImage(imageX01, 600, 550, 125.7, 19.4);

		// 塗りつぶし色設定
		gc.setFill(colorFill);

		// 発射時間一覧件数分、ループ
		for(int i = 0; i < 3; i++){

			// 発射時間＋１
			timeFires[i]++;

			// ビーム発射タイミングの場合、
			if(timeFires[i] > 150 && timeFires[i] % 2 == 0){

				// ビーム発射イメージ描画
				gc.fillRect(520 + i * 50 - 600, 450 + i * 50 + 19.4 / 2 - 1, 600, 2);

			}

			// 発射が終わったら、
			if(timeFires[i] > 210){
				// 時間を元に戻す
				timeFires[i] = (int)(Math.random() * 90);
			}

		} // end for 発射時間一覧件数分、ループ

	} // end paint
}
