import javafx.scene.image.Image;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
 * フェニックス−ピカ
 */
public class KCanvasT35Pika extends KCanvas implements KConstant {

	/** 時間 */
	private		int			time				= -100;

	/** 初回フラグ */
	private		boolean		flgFirst			= true;

	/** 前景色 */
	private		Color[]		colorForegrounds	= {
		Color.color( 0.2, 0.2, 0.0),
		Color.color( 0.4, 0.4, 0.0),
		Color.color( 0.6, 0.6, 0.0),
		Color.color( 0.6, 0.6, 0.0),
		Color.color( 0.6, 0.6, 0.0),
		Color.color( 0.6, 0.6, 0.0),
		Color.color( 0.4, 0.4, 0.0),
		Color.color( 0.2, 0.2, 0.0),
	};

	/**
	 * コンストラクタ
	 */
	public KCanvasT35Pika(KPanel panel){

		super(panel, WIDTH, HEIGHT);

	}

	/**
	 * 初期化
	 * <pre>
	 * 時間を戻します。
	 * </pre>
	 */
	public void init(){

	} // end init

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

		// GraphicsContextを取得
		GraphicsContext gc = super.getGraphicsContext2D();

		// クリア
		gc.clearRect(0, 0, WIDTH, HEIGHT);

		// 時間がきたら、
		if(time >= 0){

			// 最初の時間の場合、
			if(time == 0){

				// ピカが初めての場合、
				if(flgFirst){

					// フェニックス光る
					((KCtrlSKK)panel.getKCtrl()).shineT35();

					// 初回ではない
					flgFirst = false;

				} // end if ピカが初めての場合

			} // end if 最初の時間の場合

			// ピカ
			if(time < colorForegrounds.length){

				// 色
				gc.setFill(this.colorForegrounds[time]);

				// 塗りつぶし
				gc.fillRect(0, 0, WIDTH, HEIGHT);

			// ピカ終わり
			}else{

				// 0.5
				if(Math.random() < 0.5){

					// 連続ピカ。時間を初期化
					time = -10 - (int)(Math.random() * 10);

				// 0.5
				}else{

					// 時間を離してピカ。時間を初期化
					time = -100 - (int)(Math.random() * 300);

					// 初回フラグを初期化
					flgFirst = true;

				}

			} // end if

		} // end if 時間がきたら

	} // end paint

}
